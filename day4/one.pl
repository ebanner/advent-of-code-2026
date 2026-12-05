take(N, List, Prefix) :-
    length(Prefix, N),
    append(Prefix, _, List).

barcode(Pattern, Barcode) :-
  maplist(
    [C, Color]>>(
      member(C, ['r', 'o', 'y'])
      -> Color = C
      ;  member(Color, ['r', 'o', 'y'])
    ),
    Pattern,
    Barcode
  ).

main(Pattern, Result) :-
  barcode(Pattern, Results).

