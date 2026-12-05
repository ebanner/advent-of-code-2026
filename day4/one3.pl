:- initialization(init).
:- table main/2.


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


barcode(Pattern, Barcode) :-
  maplist(
    [C, Color]>>(
      member(C, ['r', 'o', 'y', 'g', 'b', 'v'])
      -> Color = C
      ;  member(Color, ['r', 'o', 'y', 'g', 'b', 'v'])
    ),
    Pattern,
    Barcode
  ).


main(Pattern, Result) :-
  string_chars(Pattern, Chars),

  aggregate_all(
    min(N, Prefix),
    (
      barcode(Chars, Barcode),
      once(tile(Barcode, Prefix)),
      length(Prefix, N)
    ),
    min(_, Prefix)
  ),

  string_chars(Result, Prefix).


init :-
  length(Patterns, 3967),
  maplist(read_line_to_string(user_input), Patterns),
  maplist(main, Patterns, Prefixes),
  maplist(string_length, Prefixes, Lengths),
  sum_list(Lengths, Result),
  writeln(Result).
