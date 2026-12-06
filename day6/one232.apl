edges ← (7 8) (6 9) (6 8) (1 4) (1 6) (5 7) (5 6) (5 2) (9 2) (9 4) (3 1) (8 3)

lines ← ⊃ ⎕NGET 'output' 1

edges ← ⍎¨ lines

W ← 1 @ edges ⊢ N ⍴⍨ N , N ← ⌈/ ∊ edges

corners ← ⍸ 2 = +/ W = 1

V ← ↑ {0 @ ⍵ ⊢ N ⍴ N}¨ corners

n ← N * 0.5

step ← (⊢ ⌊ ⌊.+∘W)

⍸ ∧/ (n-1) = ⍉ step ⍣≡ V
