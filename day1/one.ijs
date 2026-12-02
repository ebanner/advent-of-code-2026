lines ← cutLF fread 'input'

ids ← ⍎¨ lines

counts ← (≢,↑) ⌸⍨ ids

×/ 3 ↑ 1 ⌷"1 ⍒⍨ counts
