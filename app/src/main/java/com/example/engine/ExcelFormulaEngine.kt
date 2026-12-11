package com.example.engine

import com.example.model.CellCoord
import com.example.model.ExcelValue
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.pow
import kotlin.math.round

object ExcelFormulaEngine {

    private val CELL_REF_REGEX = Regex("""^\$?([A-Z]+)\$?(\d+)$""", RegexOption.IGNORE_CASE)
    private val INNER_FUNC_REGEX = Regex("""([A-Z0-9_]+)\(([^()]*)\)""", RegexOption.IGNORE_CASE)
    private val INLINE_CELL_REGEX = Regex("""\$?[A-Z]+\$?\d+""", RegexOption.IGNORE_CASE)

    fun colLetterToIndex(col: String): Int {
        var res = 0
        for (ch in col.uppercase()) {
            res = res * 26 + (ch.code - 64)
        }
        return res - 1
    }

    fun parseCellRef(ref: String): CellCoord? {
        val clean = ref.replace("$", "").trim().uppercase()
        val match = CELL_REF_REGEX.matchEntire(clean) ?: return null
        val col = colLetterToIndex(match.groupValues[1])
        val row = match.groupValues[2].toIntOrNull()?.minus(1) ?: return null
        if (row < 0 || col < 0) return null
        return CellCoord(row = row, col = col)
    }

    fun getCellValue(
        grid: List<List<ExcelValue>>,
        refStr: String,
        depth: Int = 0
    ): ExcelValue {
        if (depth > 15) return ExcelValue.Error("#REF!")
        val pos = parseCellRef(refStr) ?: return ExcelValue.Num(0.0)
        val raw = grid.getOrNull(pos.row)?.getOrNull(pos.col) ?: return ExcelValue.Empty
        if (raw is ExcelValue.Text && raw.value.startsWith("=")) {
            return evaluate(raw.value, grid, depth + 1)
        }
        return raw
    }

    fun expandRange(grid: List<List<ExcelValue>>, rangeStr: String, depth: Int = 0): List<ExcelValue> {
        val parts = rangeStr.replace("$", "").trim().split(":")
        if (parts.size != 2) return listOf(getCellValue(grid, rangeStr, depth))
        val start = parseCellRef(parts[0]) ?: return emptyList()
        val end = parseCellRef(parts[1]) ?: return emptyList()
        val values = mutableListOf<ExcelValue>()
        for (r in minOf(start.row, end.row)..maxOf(start.row, end.row)) {
            for (c in minOf(start.col, end.col)..maxOf(start.col, end.col)) {
                val cell = grid.getOrNull(r)?.getOrNull(c) ?: ExcelValue.Empty
                if (cell is ExcelValue.Text && cell.value.startsWith("=")) {
                    values.add(evaluate(cell.value, grid, depth + 1))
                } else {
                    values.add(cell)
                }
            }
        }
        return values
    }

    fun getRangeMatrix(grid: List<List<ExcelValue>>, rangeStr: String, depth: Int = 0): List<List<ExcelValue>> {
        val parts = rangeStr.replace("$", "").trim().split(":")
        if (parts.size != 2) return listOf(listOf(getCellValue(grid, rangeStr, depth)))
        val start = parseCellRef(parts[0]) ?: return emptyList()
        val end = parseCellRef(parts[1]) ?: return emptyList()
        val matrix = mutableListOf<List<ExcelValue>>()
        for (r in minOf(start.row, end.row)..maxOf(start.row, end.row)) {
            val rowList = mutableListOf<ExcelValue>()
            for (c in minOf(start.col, end.col)..maxOf(start.col, end.col)) {
                val cell = grid.getOrNull(r)?.getOrNull(c) ?: ExcelValue.Empty
                rowList.add(
                    if (cell is ExcelValue.Text && cell.value.startsWith("=")) {
                        evaluate(cell.value, grid, depth + 1)
                    } else {
                        cell
                    }
                )
            }
            matrix.add(rowList)
        }
        return matrix
    }

    fun splitExcelArgs(argStr: String): List<String> {
        val args = mutableListOf<String>()
        val current = StringBuilder()
        var depth = 0
        var inQuotes = false
        for (ch in argStr) {
            when {
                ch == '"' -> {
                    inQuotes = !inQuotes
                    current.append(ch)
                }
                !inQuotes -> {
                    if (ch == '(') depth++
                    if (ch == ')') depth--
                    if ((ch == ',' || ch == ';') && depth == 0) {
                        args.add(current.toString().trim())
                        current.clear()
                    } else {
                        current.append(ch)
                    }
                }
                else -> current.append(ch)
            }
        }
        if (current.toString().trim().isNotEmpty()) {
            args.add(current.toString().trim())
        }
        return args
    }

    fun evalCondition(value: ExcelValue, criteriaRaw: ExcelValue): Boolean {
        val crit = criteriaRaw.rawComparableString().removeSurrounding("\"").trim()
        val opMatch = Regex("""^(>=|<=|<>|>|<|=)(.*)$""").matchEntire(crit)
        if (opMatch != null) {
            val op = opMatch.groupValues[1]
            val targetRaw = opMatch.groupValues[2].trim()
            val targetNum = targetRaw.toDoubleOrNull()
            val valNum = value.asDoubleOrNull()
            if (targetNum != null && valNum != null) {
                return when (op) {
                    ">" -> valNum > targetNum
                    "<" -> valNum < targetNum
                    ">=" -> valNum >= targetNum
                    "<=" -> valNum <= targetNum
                    "<>" -> valNum != targetNum
                    "=" -> valNum == targetNum
                    else -> false
                }
            }
            val vStr = value.rawComparableString()
            return when (op) {
                "<>" -> !vStr.equals(targetRaw, ignoreCase = true)
                "=" -> vStr.equals(targetRaw, ignoreCase = true)
                else -> false
            }
        }
        val critNum = crit.toDoubleOrNull()
        val valNum = value.asDoubleOrNull()
        if (critNum != null && valNum != null) {
            return valNum == critNum
        }
        return value.rawComparableString().equals(crit, ignoreCase = true)
    }

    fun evaluate(formulaInput: String, grid: List<List<ExcelValue>>, depth: Int = 0): ExcelValue {
        if (depth > 15) return ExcelValue.Error("#REF!")
        return try {
            val trimmed = formulaInput.trim()
            if (!trimmed.startsWith("=")) {
                val num = trimmed.toDoubleOrNull()
                return if (num != null) ExcelValue.Num(num) else ExcelValue.Text(trimmed)
            }
            var expr = trimmed.drop(1).trim()
            var safety = 0
            while (INNER_FUNC_REGEX.containsMatchIn(expr) && safety < 25) {
                safety++
                val match = INNER_FUNC_REGEX.find(expr) ?: break
                val fnName = match.groupValues[1].uppercase()
                val rawArgs = match.groupValues[2]
                val args = splitExcelArgs(rawArgs)
                val result = evaluateFunction(fnName, args, grid, depth)
                val replacement = when (result) {
                    is ExcelValue.Text -> "\"${result.value}\""
                    is ExcelValue.Bool -> if (result.value) "TRUE" else "FALSE"
                    is ExcelValue.Num -> if (result.value % 1.0 == 0.0) result.value.toLong().toString() else result.value.toString()
                    is ExcelValue.Error -> "\"${result.code}\""
                    ExcelValue.Empty -> "\"\""
                }
                expr = expr.replaceRange(match.range, replacement)
            }

            evaluateFinalExpression(expr, grid, depth)
        } catch (_: Throwable) {
            ExcelValue.Error("#ERROR!")
        }
    }

    private fun evaluateFunction(
        fn: String,
        args: List<String>,
        grid: List<List<ExcelValue>>,
        depth: Int
    ): ExcelValue {
        fun evalSingle(tokenRaw: String): ExcelValue {
            val token = tokenRaw.trim()
            if (token.isEmpty()) return ExcelValue.Empty
            if (token.startsWith("\"") && token.endsWith("\"") && token.length >= 2) {
                val inner = token.substring(1, token.length - 1)
                return if (inner.startsWith("#")) ExcelValue.Error(inner) else ExcelValue.Text(inner)
            }
            if (token.equals("TRUE", ignoreCase = true)) return ExcelValue.Bool(true)
            if (token.equals("FALSE", ignoreCase = true)) return ExcelValue.Bool(false)
            if (CELL_REF_REGEX.matches(token)) return getCellValue(grid, token, depth)
            token.toDoubleOrNull()?.let { return ExcelValue.Num(it) }

            val cmpMatch = Regex("""^(.+?)(>=|<=|<>|>|<|=)(.+)$""").matchEntire(token)
            if (cmpMatch != null) {
                val left = evalSingle(cmpMatch.groupValues[1])
                val op = cmpMatch.groupValues[2]
                val right = evalSingle(cmpMatch.groupValues[3])
                val lNum = left.asDoubleOrNull()
                val rNum = right.asDoubleOrNull()
                val res = if (lNum != null && rNum != null) {
                    when (op) {
                        ">" -> lNum > rNum
                        "<" -> lNum < rNum
                        ">=" -> lNum >= rNum
                        "<=" -> lNum <= rNum
                        "<>" -> lNum != rNum
                        "=" -> lNum == rNum
                        else -> false
                    }
                } else {
                    val ls = left.rawComparableString()
                    val rs = right.rawComparableString()
                    when (op) {
                        "<>" -> !ls.equals(rs, ignoreCase = true)
                        "=" -> ls.equals(rs, ignoreCase = true)
                        else -> false
                    }
                }
                return ExcelValue.Bool(res)
            }

            return evaluateFinalExpression(token, grid, depth)
        }

        fun collectNumbers(argList: List<String>): List<Double> {
            val nums = mutableListOf<Double>()
            for (a in argList) {
                if (a.contains(":")) {
                    for (v in expandRange(grid, a, depth)) {
                        if (v is ExcelValue.Num) nums.add(v.value)
                    }
                } else {
                    val v = evalSingle(a)
                    if (v is ExcelValue.Num) nums.add(v.value)
                }
            }
            return nums
        }

        return when (fn) {
            "SUM" -> ExcelValue.Num(collectNumbers(args).sum())
            "AVERAGE" -> {
                val nums = collectNumbers(args)
                if (nums.isEmpty()) ExcelValue.Error("#DIV/0!") else ExcelValue.Num(nums.average())
            }
            "MAX" -> ExcelValue.Num(collectNumbers(args).maxOrNull() ?: 0.0)
            "MIN" -> ExcelValue.Num(collectNumbers(args).minOrNull() ?: 0.0)
            "COUNT" -> ExcelValue.Num(collectNumbers(args).size.toDouble())
            "COUNTA" -> {
                var count = 0
                for (a in args) {
                    val vals = if (a.contains(":")) expandRange(grid, a, depth) else listOf(evalSingle(a))
                    count += vals.count { it !is ExcelValue.Empty && it.rawComparableString().isNotEmpty() }
                }
                ExcelValue.Num(count.toDouble())
            }
            "COUNTBLANK" -> {
                var count = 0
                for (a in args) {
                    val vals = if (a.contains(":")) expandRange(grid, a, depth) else listOf(evalSingle(a))
                    count += vals.count { it is ExcelValue.Empty || it.rawComparableString().isEmpty() }
                }
                ExcelValue.Num(count.toDouble())
            }
            "IF" -> {
                val cond = isTruthy(evalSingle(args.getOrElse(0) { "" }))
                if (cond) evalSingle(args.getOrElse(1) { "" })
                else if (args.size > 2) evalSingle(args[2]) else ExcelValue.Bool(false)
            }
            "AND" -> ExcelValue.Bool(args.all { isTruthy(evalSingle(it)) })
            "OR" -> ExcelValue.Bool(args.any { isTruthy(evalSingle(it)) })
            "IFS" -> {
                var res: ExcelValue = ExcelValue.Error("#N/A")
                var i = 0
                while (i < args.size - 1) {
                    if (isTruthy(evalSingle(args[i]))) {
                        res = evalSingle(args[i + 1])
                        break
                    }
                    i += 2
                }
                res
            }
            "IFERROR" -> {
                val v = evalSingle(args.getOrElse(0) { "" })
                if (v is ExcelValue.Error) evalSingle(args.getOrElse(1) { "" }) else v
            }
            "SUMIF" -> {
                val critRange = expandRange(grid, args.getOrElse(0) { "" }, depth)
                val crit = evalSingle(args.getOrElse(1) { "" })
                val sumRange = if (args.size > 2) expandRange(grid, args[2], depth) else critRange
                var total = 0.0
                for (i in critRange.indices) {
                    if (evalCondition(critRange[i], crit)) {
                        total += sumRange.getOrNull(i)?.asDoubleOrNull() ?: 0.0
                    }
                }
                ExcelValue.Num(total)
            }
            "COUNTIF" -> {
                val critRange = expandRange(grid, args.getOrElse(0) { "" }, depth)
                val crit = evalSingle(args.getOrElse(1) { "" })
                ExcelValue.Num(critRange.count { evalCondition(it, crit) }.toDouble())
            }
            "COUNTIFS" -> {
                val r1 = expandRange(grid, args.getOrElse(0) { "" }, depth)
                val c1 = evalSingle(args.getOrElse(1) { "" })
                val r2 = if (args.size > 2) expandRange(grid, args[2], depth) else r1
                val c2 = if (args.size > 3) evalSingle(args[3]) else c1
                var count = 0
                for (i in r1.indices) {
                    val v2 = r2.getOrNull(i) ?: ExcelValue.Empty
                    if (evalCondition(r1[i], c1) && evalCondition(v2, c2)) count++
                }
                ExcelValue.Num(count.toDouble())
            }
            "SUMIFS" -> {
                val sumR = expandRange(grid, args.getOrElse(0) { "" }, depth)
                val r1 = expandRange(grid, args.getOrElse(1) { "" }, depth)
                val c1 = evalSingle(args.getOrElse(2) { "" })
                val r2 = if (args.size > 3) expandRange(grid, args[3], depth) else r1
                val c2 = if (args.size > 4) evalSingle(args[4]) else c1
                var total = 0.0
                for (i in sumR.indices) {
                    val v1 = r1.getOrNull(i) ?: ExcelValue.Empty
                    val v2 = r2.getOrNull(i) ?: ExcelValue.Empty
                    if (evalCondition(v1, c1) && evalCondition(v2, c2)) {
                        total += sumR[i].asDoubleOrNull() ?: 0.0
                    }
                }
                ExcelValue.Num(total)
            }
            "AVERAGEIF" -> {
                val critR = expandRange(grid, args.getOrElse(0) { "" }, depth)
                val crit = evalSingle(args.getOrElse(1) { "" })
                val avgR = if (args.size > 2) expandRange(grid, args[2], depth) else critR
                var total = 0.0
                var cnt = 0
                for (i in critR.indices) {
                    if (evalCondition(critR[i], crit)) {
                        val n = avgR.getOrNull(i)?.asDoubleOrNull()
                        if (n != null) {
                            total += n
                            cnt++
                        }
                    }
                }
                if (cnt == 0) ExcelValue.Error("#DIV/0!") else ExcelValue.Num(total / cnt)
            }
            "VLOOKUP" -> {
                val lookupVal = evalSingle(args.getOrElse(0) { "" }).rawComparableString()
                val table = getRangeMatrix(grid, args.getOrElse(1) { "" }, depth)
                val colIdx = (evalSingle(args.getOrElse(2) { "1" }).asDoubleOrNull()?.toInt() ?: 1) - 1
                var found: ExcelValue = ExcelValue.Error("#N/A")
                for (row in table) {
                    if (row.firstOrNull()?.rawComparableString().equals(lookupVal, ignoreCase = true)) {
                        found = row.getOrNull(colIdx) ?: ExcelValue.Error("#REF!")
                        break
                    }
                }
                found
            }
            "HLOOKUP" -> {
                val lookupVal = evalSingle(args.getOrElse(0) { "" }).rawComparableString()
                val table = getRangeMatrix(grid, args.getOrElse(1) { "" }, depth)
                val rowIdx = (evalSingle(args.getOrElse(2) { "1" }).asDoubleOrNull()?.toInt() ?: 1) - 1
                var found: ExcelValue = ExcelValue.Error("#N/A")
                val headerRow = table.firstOrNull()
                if (headerRow != null) {
                    for (c in headerRow.indices) {
                        if (headerRow[c].rawComparableString().equals(lookupVal, ignoreCase = true)) {
                            found = table.getOrNull(rowIdx)?.getOrNull(c) ?: ExcelValue.Error("#REF!")
                            break
                        }
                    }
                }
                found
            }
            "XLOOKUP" -> {
                val lookupVal = evalSingle(args.getOrElse(0) { "" }).rawComparableString()
                val lookupArr = expandRange(grid, args.getOrElse(1) { "" }, depth)
                val returnArr = expandRange(grid, args.getOrElse(2) { "" }, depth)
                val notFound = if (args.size > 3) evalSingle(args[3]) else ExcelValue.Error("#N/A")
                var found = notFound
                for (i in lookupArr.indices) {
                    if (lookupArr[i].rawComparableString().equals(lookupVal, ignoreCase = true)) {
                        found = returnArr.getOrNull(i) ?: notFound
                        break
                    }
                }
                found
            }
            "MATCH" -> {
                val lookupVal = evalSingle(args.getOrElse(0) { "" }).rawComparableString()
                val lookupArr = expandRange(grid, args.getOrElse(1) { "" }, depth)
                val idx = lookupArr.indexOfFirst { it.rawComparableString().equals(lookupVal, ignoreCase = true) }
                if (idx >= 0) ExcelValue.Num((idx + 1).toDouble()) else ExcelValue.Error("#N/A")
            }
            "INDEX" -> {
                val matrix = getRangeMatrix(grid, args.getOrElse(0) { "" }, depth)
                val r = (evalSingle(args.getOrElse(1) { "1" }).asDoubleOrNull()?.toInt() ?: 1) - 1
                val c = if (args.size > 2) (evalSingle(args[2]).asDoubleOrNull()?.toInt() ?: 1) - 1 else 0
                matrix.getOrNull(r)?.getOrNull(c) ?: ExcelValue.Error("#REF!")
            }
            "LEFT" -> {
                val str = evalSingle(args.getOrElse(0) { "" }).rawComparableString()
                val n = evalSingle(args.getOrElse(1) { "1" }).asDoubleOrNull()?.toInt() ?: 1
                ExcelValue.Text(str.take(n.coerceAtLeast(0)))
            }
            "RIGHT" -> {
                val str = evalSingle(args.getOrElse(0) { "" }).rawComparableString()
                val n = evalSingle(args.getOrElse(1) { "1" }).asDoubleOrNull()?.toInt() ?: 1
                ExcelValue.Text(str.takeLast(n.coerceAtLeast(0)))
            }
            "MID" -> {
                val str = evalSingle(args.getOrElse(0) { "" }).rawComparableString()
                val start = (evalSingle(args.getOrElse(1) { "1" }).asDoubleOrNull()?.toInt() ?: 1) - 1
                val len = evalSingle(args.getOrElse(2) { "0" }).asDoubleOrNull()?.toInt() ?: 0
                if (start < 0 || start >= str.length) ExcelValue.Text("")
                else ExcelValue.Text(str.substring(start, (start + len).coerceAtMost(str.length)))
            }
            "LEN" -> ExcelValue.Num(evalSingle(args.getOrElse(0) { "" }).rawComparableString().length.toDouble())
            "TRIM" -> ExcelValue.Text(
                evalSingle(args.getOrElse(0) { "" }).rawComparableString().trim().replace(Regex("""\s+"""), " ")
            )
            "UPPER" -> ExcelValue.Text(evalSingle(args.getOrElse(0) { "" }).rawComparableString().uppercase())
            "LOWER" -> ExcelValue.Text(evalSingle(args.getOrElse(0) { "" }).rawComparableString().lowercase())
            "PROPER" -> {
                val words = evalSingle(args.getOrElse(0) { "" }).rawComparableString().lowercase().split(Regex("""\s+"""))
                ExcelValue.Text(words.joinToString(" ") { w -> w.replaceFirstChar { it.uppercase() } })
            }
            "CONCAT", "CONCATENATE" -> {
                ExcelValue.Text(args.joinToString("") { evalSingle(it).rawComparableString() })
            }
            "TEXTJOIN" -> {
                val delim = evalSingle(args.getOrElse(0) { "" }).rawComparableString()
                val ignoreEmpty = isTruthy(evalSingle(args.getOrElse(1) { "TRUE" }))
                val items = mutableListOf<String>()
                for (i in 2 until args.size) {
                    val vals = if (args[i].contains(":")) expandRange(grid, args[i], depth) else listOf(evalSingle(args[i]))
                    vals.forEach { v ->
                        val s = v.rawComparableString()
                        if (!ignoreEmpty || s.isNotEmpty()) items.add(s)
                    }
                }
                ExcelValue.Text(items.joinToString(delim))
            }
            "FIND", "SEARCH" -> {
                val needle = evalSingle(args.getOrElse(0) { "" }).rawComparableString()
                val haystack = evalSingle(args.getOrElse(1) { "" }).rawComparableString()
                val idx = haystack.indexOf(needle, ignoreCase = (fn == "SEARCH"))
                if (idx >= 0) ExcelValue.Num((idx + 1).toDouble()) else ExcelValue.Error("#VALUE!")
            }
            "ROUND" -> {
                val num = evalSingle(args.getOrElse(0) { "0" }).asDoubleOrNull() ?: 0.0
                val digits = evalSingle(args.getOrElse(1) { "0" }).asDoubleOrNull()?.toInt() ?: 0
                val factor = 10.0.pow(digits)
                ExcelValue.Num(round(num * factor) / factor)
            }
            "ROUNDUP" -> {
                val num = evalSingle(args.getOrElse(0) { "0" }).asDoubleOrNull() ?: 0.0
                val digits = evalSingle(args.getOrElse(1) { "0" }).asDoubleOrNull()?.toInt() ?: 0
                val factor = 10.0.pow(digits)
                val rounded = if (num >= 0) ceil(num * factor) else floor(num * factor)
                ExcelValue.Num(rounded / factor)
            }
            "ROUNDDOWN", "INT" -> {
                val num = evalSingle(args.getOrElse(0) { "0" }).asDoubleOrNull() ?: 0.0
                val digits = if (fn == "INT") 0 else (evalSingle(args.getOrElse(1) { "0" }).asDoubleOrNull()?.toInt() ?: 0)
                val factor = 10.0.pow(digits)
                ExcelValue.Num(floor(num * factor) / factor)
            }
            "MOD" -> {
                val num = evalSingle(args.getOrElse(0) { "0" }).asDoubleOrNull() ?: 0.0
                val div = evalSingle(args.getOrElse(1) { "1" }).asDoubleOrNull() ?: 0.0
                if (div == 0.0) ExcelValue.Error("#DIV/0!") else ExcelValue.Num(num % div)
            }
            "ABS" -> ExcelValue.Num(abs(evalSingle(args.getOrElse(0) { "0" }).asDoubleOrNull() ?: 0.0))
            "LARGE" -> {
                val nums = collectNumbers(listOf(args.getOrElse(0) { "" })).sortedDescending()
                val k = (evalSingle(args.getOrElse(1) { "1" }).asDoubleOrNull()?.toInt() ?: 1) - 1
                nums.getOrNull(k)?.let { ExcelValue.Num(it) } ?: ExcelValue.Error("#NUM!")
            }
            "SMALL" -> {
                val nums = collectNumbers(listOf(args.getOrElse(0) { "" })).sorted()
                val k = (evalSingle(args.getOrElse(1) { "1" }).asDoubleOrNull()?.toInt() ?: 1) - 1
                nums.getOrNull(k)?.let { ExcelValue.Num(it) } ?: ExcelValue.Error("#NUM!")
            }
            "SUMPRODUCT" -> {
                val arr1 = expandRange(grid, args.getOrElse(0) { "" }, depth).map { it.asDoubleOrNull() ?: 0.0 }
                val arr2 = expandRange(grid, args.getOrElse(1) { "" }, depth).map { it.asDoubleOrNull() ?: 0.0 }
                var sum = 0.0
                for (i in 0 until minOf(arr1.size, arr2.size)) {
                    sum += arr1[i] * arr2[i]
                }
                ExcelValue.Num(sum)
            }
            "PMT" -> {
                val rate = evalSingle(args.getOrElse(0) { "0" }).asDoubleOrNull() ?: 0.0
                val nper = evalSingle(args.getOrElse(1) { "1" }).asDoubleOrNull() ?: 1.0
                val pv = evalSingle(args.getOrElse(2) { "0" }).asDoubleOrNull() ?: 0.0
                if (rate == 0.0) ExcelValue.Num(round((-pv / nper) * 100.0) / 100.0)
                else {
                    val pmt = (rate * pv) / (1.0 - (1.0 + rate).pow(-nper))
                    ExcelValue.Num(round(-pmt))
                }
            }
            else -> ExcelValue.Error("#NAME?")
        }
    }

    private fun evaluateFinalExpression(exprRaw: String, grid: List<List<ExcelValue>>, depth: Int): ExcelValue {
        val expr = exprRaw.trim()
        if (expr.isEmpty()) return ExcelValue.Empty
        if (expr.startsWith("\"") && expr.endsWith("\"") && expr.length >= 2 && !expr.drop(1).dropLast(1).contains("\"")) {
            val inner = expr.substring(1, expr.length - 1)
            return if (inner.startsWith("#")) ExcelValue.Error(inner) else ExcelValue.Text(inner)
        }
        if (expr.equals("TRUE", ignoreCase = true)) return ExcelValue.Bool(true)
        if (expr.equals("FALSE", ignoreCase = true)) return ExcelValue.Bool(false)

        // Handle '&' string concatenation outside quotes
        if (containsOutsideQuotes(expr, '&')) {
            val parts = splitOutsideQuotes(expr, '&')
            val joined = parts.joinToString("") { part ->
                val p = part.trim()
                if (p.startsWith("\"") && p.endsWith("\"") && p.length >= 2) {
                    p.substring(1, p.length - 1)
                } else if (CELL_REF_REGEX.matches(p)) {
                    getCellValue(grid, p, depth).rawComparableString()
                } else {
                    evaluateFinalExpression(p, grid, depth).rawComparableString()
                }
            }
            return ExcelValue.Text(joined)
        }

        // Replace cell refs with values for arithmetic
        var foundError: ExcelValue.Error? = null
        val replaced = INLINE_CELL_REGEX.replace(expr) { match ->
            val v = getCellValue(grid, match.value, depth)
            when (v) {
                is ExcelValue.Num -> if (v.value % 1.0 == 0.0) v.value.toLong().toString() else v.value.toString()
                is ExcelValue.Text -> "\"${v.value}\""
                is ExcelValue.Bool -> if (v.value) "1" else "0"
                is ExcelValue.Error -> {
                    if (foundError == null) foundError = v
                    "0"
                }
                ExcelValue.Empty -> "0"
            }
        }
        foundError?.let { return it }

        if (replaced.startsWith("\"") && replaced.endsWith("\"") && replaced.length >= 2 && !replaced.drop(1).dropLast(1).contains("\"")) {
            return ExcelValue.Text(replaced.substring(1, replaced.length - 1))
        }

        if (Regex("""^[0-9+\-*/^().\s]+$""").matches(replaced)) {
            val calc = MathParser(replaced).parse()
            if (calc.isInfinite() || calc.isNaN()) return ExcelValue.Error("#DIV/0!")
            val rounded = round(calc * 10000.0) / 10000.0
            return ExcelValue.Num(rounded)
        }

        return ExcelValue.Text(replaced.removeSurrounding("\""))
    }

    private fun containsOutsideQuotes(text: String, target: Char): Boolean {
        var inQuotes = false
        for (ch in text) {
            if (ch == '"') inQuotes = !inQuotes
            else if (!inQuotes && ch == target) return true
        }
        return false
    }

    private fun splitOutsideQuotes(text: String, delimiter: Char): List<String> {
        val result = mutableListOf<String>()
        val sb = StringBuilder()
        var inQuotes = false
        for (ch in text) {
            if (ch == '"') {
                inQuotes = !inQuotes
                sb.append(ch)
            } else if (!inQuotes && ch == delimiter) {
                result.add(sb.toString())
                sb.clear()
            } else {
                sb.append(ch)
            }
        }
        result.add(sb.toString())
        return result
    }

    private fun isTruthy(v: ExcelValue): Boolean = when (v) {
        is ExcelValue.Bool -> v.value
        is ExcelValue.Num -> v.value != 0.0
        is ExcelValue.Text -> v.value.isNotEmpty() && !v.value.equals("FALSE", ignoreCase = true)
        else -> false
    }

    private class MathParser(private val input: String) {
        private var pos = -1
        private var ch: Int = -1

        private fun nextChar() {
            ch = if (++pos < input.length) input[pos].code else -1
        }

        private fun eat(charToEat: Int): Boolean {
            while (ch == ' '.code) nextChar()
            if (ch == charToEat) {
                nextChar()
                return true
            }
            return false
        }

        fun parse(): Double {
            nextChar()
            val x = parseExpression()
            if (pos < input.length) throw IllegalArgumentException("Unexpected char: ${ch.toChar()}")
            return x
        }

        private fun parseExpression(): Double {
            var x = parseTerm()
            while (true) {
                when {
                    eat('+'.code) -> x += parseTerm()
                    eat('-'.code) -> x -= parseTerm()
                    else -> return x
                }
            }
        }

        private fun parseTerm(): Double {
            var x = parsePower()
            while (true) {
                when {
                    eat('*'.code) -> x *= parsePower()
                    eat('/'.code) -> {
                        val denom = parsePower()
                        x = if (denom == 0.0) Double.POSITIVE_INFINITY else x / denom
                    }
                    else -> return x
                }
            }
        }

        private fun parsePower(): Double {
            var x = parseFactor()
            if (eat('^'.code)) {
                x = x.pow(parsePower())
            }
            return x
        }

        private fun parseFactor(): Double {
            if (eat('+'.code)) return parseFactor()
            if (eat('-'.code)) return -parseFactor()
            val x: Double
            val startPos = pos
            if (eat('('.code)) {
                x = parseExpression()
                eat(')'.code)
            } else if ((ch in '0'.code..'9'.code) || ch == '.'.code) {
                while ((ch in '0'.code..'9'.code) || ch == '.'.code) nextChar()
                x = input.substring(startPos, pos).toDouble()
            } else {
                throw IllegalArgumentException("Unexpected char")
            }
            return x
        }
    }
}
