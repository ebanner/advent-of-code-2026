def parse(line):
    u, V = line.split('-')
    edges = [(int(u), int(v)) for v in V.split(',')]
    return edges


def get_edges():
    with open('input') as f:
        lines = [line.strip() for line in f.readlines()]
    
    edges = []
    for line in lines:
        edges_ = parse(line)
        edges.extend(edges_)
    
    edges = edges + [(v, u) for u, v in edges]

    return edges


if __name__ == '__main__':
    edges = get_edges()

    with open('output', 'w') as f:
        for u, v in edges:
            f.write(f'{u} {v}\n')
