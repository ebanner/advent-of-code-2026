lines ← ⊃ ⎕NGET 'output' 1
edges ← ⍎¨ lines

{
  W←1@⍵⊢N⍴⍨N,N←⌈/∊⍵
  ⍸∧/(1-⍨(≢∪∊⍵)*0.5)=⍉(⊢⌊⌊.+∘W)⍣≡↑{0@⍵⊢N⍴N}¨⍸2=+/W=1
}
