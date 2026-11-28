package com.example.bitwise_assignment

val sortingAlgorithms = listOf(
    "Bubble Sort",
    "Selection Sort",
    "Insertion Sort",
    "Merge Sort",
    "Quick Sort"
)

fun <T : Comparable<T>> sortData(
    data: List<T>,
    algorithm: String,
    ascending: Boolean
): List<T> {
    return when (algorithm) {
        "Bubble Sort" -> bubbleSort(data, ascending)
        "Selection Sort" -> selectionSort(data, ascending)
        "Insertion Sort" -> insertionSort(data, ascending)
        "Merge Sort" -> mergeSort(data, ascending)
        "Quick Sort" -> quickSort(data, ascending)
        else -> data
    }
}

private fun <T : Comparable<T>> shouldSwap(
    first: T,
    second: T,
    ascending: Boolean
): Boolean {
    return if (ascending) first > second else first < second
}

private fun <T : Comparable<T>> bubbleSort(
    data: List<T>,
    ascending: Boolean
): List<T> {
    val arr = data.toMutableList()

    for (i in arr.indices) {
        for (j in 0 until arr.size - i - 1) {
            if (shouldSwap(arr[j], arr[j + 1], ascending)) {
                val temp = arr[j]
                arr[j] = arr[j + 1]
                arr[j + 1] = temp
            }
        }
    }

    return arr
}

private fun <T : Comparable<T>> selectionSort(
    data: List<T>,
    ascending: Boolean
): List<T> {
    val arr = data.toMutableList()

    for (i in arr.indices) {
        var selectedIndex = i

        for (j in i + 1 until arr.size) {
            val better = if (ascending) {
                arr[j] < arr[selectedIndex]
            } else {
                arr[j] > arr[selectedIndex]
            }

            if (better) selectedIndex = j
        }

        val temp = arr[i]
        arr[i] = arr[selectedIndex]
        arr[selectedIndex] = temp
    }

    return arr
}

private fun <T : Comparable<T>> insertionSort(
    data: List<T>,
    ascending: Boolean
): List<T> {
    val arr = data.toMutableList()

    for (i in 1 until arr.size) {
        val key = arr[i]
        var j = i - 1

        while (j >= 0 && shouldSwap(arr[j], key, ascending)) {
            arr[j + 1] = arr[j]
            j--
        }

        arr[j + 1] = key
    }

    return arr
}

private fun <T : Comparable<T>> mergeSort(
    data: List<T>,
    ascending: Boolean
): List<T> {
    if (data.size <= 1) return data

    val middle = data.size / 2
    val left = mergeSort(data.subList(0, middle), ascending)
    val right = mergeSort(data.subList(middle, data.size), ascending)

    val merged = mutableListOf<T>()
    var i = 0
    var j = 0

    while (i < left.size && j < right.size) {
        val takeLeft = if (ascending) {
            left[i] <= right[j]
        } else {
            left[i] >= right[j]
        }

        if (takeLeft) merged.add(left[i++]) else merged.add(right[j++])
    }

    while (i < left.size) merged.add(left[i++])
    while (j < right.size) merged.add(right[j++])

    return merged
}

private fun <T : Comparable<T>> quickSort(
    data: List<T>,
    ascending: Boolean
): List<T> {
    if (data.size <= 1) return data

    val pivot = data[data.size / 2]
    val left = mutableListOf<T>()
    val middle = mutableListOf<T>()
    val right = mutableListOf<T>()

    data.forEach { value ->
        when {
            value == pivot -> middle.add(value)
            (ascending && value < pivot) ||
                    (!ascending && value > pivot) -> left.add(value)
            else -> right.add(value)
        }
    }

    return quickSort(left, ascending) + middle + quickSort(right, ascending)
}