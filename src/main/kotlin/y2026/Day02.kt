package com.emlett.aoc.y2026

object Day02 : Year2026() {
  val program by lazy { text.toList() }

  override fun part1() = program.travel()
  override fun part2() = program.sortedByDescending { distance('r', it) }.travel()

  fun List<Char>.travel() = fold('r' to 0) { (pos, total), next -> next to total + distance(pos, next) }.second

  fun distance(a: Char, b: Char) = with("roygbv") { distance(indexOf(a), indexOf(b)) }
  fun distance(a: Int, b: Int) = if (b > a) b - a else (6 - (a - b))
}
