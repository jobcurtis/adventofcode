package com.emlett.aoc.y2026

import com.emlett.aoc.utils.geometry.Point2D
import com.emlett.aoc.utils.input.parseGrid

object Day03 : Year2026() {
  val trees by lazy { text.parseGrid(invertY = false).filterValues('#'::equals).keys }

  override fun part1() = trees.sumOf { squares(it) }
  override fun part2() = trees.sumOf { squares(it, includeDiagonals = true) }

  fun squares(o: Point2D, includeDiagonals: Boolean = false) = trees
    .filter { a -> if (includeDiagonals) a.y >= o.y else a.y == o.y }
    .filter { a -> a.x > o.x }
    .count { a ->
      val dx = a.x - o.x
      val dy = a.y - o.y
      val b = Point2D(a.x - dy, a.y + dx)
      val c = Point2D(b.x - dx, b.y - dy)

      trees.contains(b) && trees.contains(c)
    }
}
