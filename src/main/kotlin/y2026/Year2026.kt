package com.emlett.aoc.y2026

import com.emlett.aoc.Puzzle

sealed class Year2026 : Puzzle() {
  final override val year = requireNotNull(Year2026::class.simpleName).digits
  final override val day = requireNotNull(this::class.simpleName).digits
}
