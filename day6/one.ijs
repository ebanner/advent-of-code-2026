edges ← (7 8);(6 9);(6 8);(1 4);(1 6);(5 7);(5 6);(5 2);(9 2);(9 4);(3 1);(8 3)

N ← ⌈/ ; edges

edges ← ≤˝ edges

A ← (N,N) ⍴ 0

A ← 1 ((,⌽˝) edges) ⊙ A

corners ← 4 2 3 7

visited ← 0 0 0 1 0 0 0 0 0

visited ∨ visited ∨⋅∧ A

visited ∨ (visited ∨ visited ∨⋅∧ A) ∨⋅∧ A

visited ∨ (visited ∨ (visited ∨ visited ∨⋅∧ A) ∨⋅∧ A) ∨⋅∧ A

visited ∨ (visited ∨ (visited ∨ (visited ∨ visited ∨⋅∧ A) ∨⋅∧ A) ∨⋅∧ A) ∨⋅∧ A

step ← (∨ ∨⋅∧∘A)

D ← step ⍣ ⍬ visited

⍳∘1"1 ⍉ D
