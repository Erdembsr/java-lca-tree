# Lowest Common Ancestor (Java)

A small Java project that finds the Lowest Common Ancestor (LCA) of two nodes
in a binary tree using recursion.

## How it works

`LibTree.lowestCommonAncestor(root, p, q)` searches both subtrees:

- if the current node is `null`, `p` or `q`, it is returned
- if `p` and `q` are found in different subtrees, the current node is the LCA
- otherwise the result comes from the side where they were found

Time complexity: O(n), space: O(h) where h is the tree height.

## Sample tree

```
           7
        /      \
     13           9
    /  \        /  \
   8    11    14    15
  /\          /     /\
12  6        4    10  2
   /\        /
  3  5      1
```

## Project structure

```
src/lca/   Node, LibTree (algorithm), GeneratorTree, LcaDemo
test/lca/  LcaTest (JUnit 5)
```

## Run

```
javac -d out src/lca/*.java
java -cp out lca.LcaDemo
```

Expected output:

```
expected=9, lca(1, 2)=9
expected=7, lca(5, 2)=7
expected=6, lca(3, 5)=6
```
