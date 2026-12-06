edges ← (7 8) (6 9) (6 8) (1 4) (1 6) (5 7) (5 6) (5 2) (9 2) (9 4) (3 1) (8 3)

N ← ⌈/ ∊ edges

A ← N N ⍴ 0

A[(⊢,⌽¨) edges] ← 1

corners ← 4 2 3 7

visited ← 0 0 0 1 0 0 0 0 0

visited ∨ visited ∨.∧ A

visited ∨ (visited ∨ visited ∨.∧ A) ∨.∧ A

visited ∨ (visited ∨ (visited ∨ visited ∨.∧ A) ∨.∧ A) ∨.∧ A

visited ∨ (visited ∨ (visited ∨ (visited ∨ visited ∨.∧ A) ∨.∧ A) ∨.∧ A) ∨.∧ A

step ← {⍵ ∨ ⍵ ∨.∧ A}

step ← (⊢ ∨ ∨.∧∘A)

step ⍣≡ visited
