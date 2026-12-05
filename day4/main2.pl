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

tile_(Prefix, Barcode) :-
  length(Barcode, N),
  repeat(Prefix, N, Tiled),
  Tiled == Barcode.

tile(Barcode, Prefix) :-
  length(Barcode, N),
  between(1, N, I),
  take(I, Barcode, Prefix),
  tile_(Prefix, Barcode).

main(Barcode, Result) :-
  once(tile(Barcode, Result)).

