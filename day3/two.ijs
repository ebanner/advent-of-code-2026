M ← '#' = > 'b' freads 'input'

trees ← j./¨ <"1 ⊢ 4 $. $. M

test ← {
  diff ← ⍵ - ⍺
  rot ← diff × 0j1
  ((⍵+rot) ∊ trees) ∧ ((⍺+rot) ∊ trees)
}

n ← ≢ trees

4 ÷⍨ n -⍨ +/ , trees test"0/ trees
