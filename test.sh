#!/bin/sh
# 全テストを実行する．すべて成功すれば終了ステータス 0，ひとつでも失敗すれば 1．
# 各 test/*.csv を GradeStat の標準入力に流し，出力を test/*.expected と比較する．
mkdir -p out
javac -d out src/*.java || exit 125   # コンパイルできない版は bisect で skip させる
status=0
for csv in test/*.csv; do
    expected="${csv%.csv}.expected"
    # tr -d '\r' は，Windows の Java が CRLF で出力しても比較できるようにするため
    if java -cp out GradeStat < "$csv" | tr -d '\r' | diff -u "$expected" - > out/diff.txt; then
        echo "ok   $csv"
    else
        echo "FAIL $csv"
        cat out/diff.txt
        status=1
    fi
done
exit $status
