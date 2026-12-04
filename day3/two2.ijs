4 ÷⍨ (≢trees) -⍨ +/ , {
  d←⍵-⍺
  ⍺∧⍥{trees ∊⍨ ⍵+0j1×d}⍵
}"0/⍨ trees ← j./¨ <"1 ⊢ 4 $. $. '#' = > 'b' freads 'input'
