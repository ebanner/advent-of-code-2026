take(N, List, Prefix) :-
  length(Prefix, N),
  append(Prefix, _, List).

repeat(Src, N, Out) :-
  length(Src, L), L > 0, N1 is N - 1,
  findall(
    X,
    (
      between(0, N1, I),
      J is I mod L,
      nth0(J, Src, X)
    ),
    Out
  ).

tile_(I, Barcode) :-
  take(I, Barcode, Prefix),
  length(Barcode, N),
  repeat(Prefix, N, Tiled),
  Tiled == Barcode.

tile(Barcode, I) :-
  length(Barcode, N),
  between(1, N, I),
  tile_(I, Barcode).

