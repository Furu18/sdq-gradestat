# gradestat

成績の CSV ファイルを読んで，統計を表示します．

## 使い方

```
% javac -d out src/*.java
% java -cp out GradeStat < test/basic.csv
```

`java -cp out GradeStat --help` で使い方を表示します．

入力の1行目はヘッダ（`name,score`）とみなして読み飛ばします．

## テスト

```
% ./test.sh
```
## メンバー

- Baba，Keke，Jiji，Furu18
