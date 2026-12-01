package com.emlett.aoc.y2026

object Day01 : Year2026() {
  val ids by lazy { integers.groupingBy { it }.eachCount().entries.sortedByDescending { it.value }.map { it.key } }

  override fun part1() = ids.take(3).reduce { a, b -> a * b }
  override fun part2() = ids.takeLast(3).reduce { a, b -> a * b }
}
