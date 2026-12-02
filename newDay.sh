DAY="$1"

if [[ -z $DAY ]]; then
    echo "Give it a day"
    exit 1
fi

RESOURCE_NAME="src/main/resources/Day${DAY}Input.txt"
if [ -e $RESOURCE_NAME ]; then
  echo "WARN: Resource already exists for this day"
else
  cp src/main/resources/DayXInput.txt $RESOURCE_NAME
fi

CODE_FOLDER="src/main/scala/aoc/Day${DAY}"
if [ -e $CODE_FOLDER ]; then
  echo "WARN: Code Folder already exists for this day"
else
  mkdir $CODE_FOLDER
  cp src/main/scala/aoc/DayX/DayX.scala $CODE_FOLDER/Day${DAY}.scala
  cp src/main/scala/aoc/DayX/DayX.txt $CODE_FOLDER/Day${DAY}.txt
fi

TEST_FOLDER="src/test/scala/aoc/Day${DAY}"
if [ -e $TEST_FOLDER ]; then
  echo "WARN: Test Folder already exists for this day"
else
  mkdir $TEST_FOLDER
  cp src/test/scala/aoc/DayX/DayXSpec.scala $TEST_FOLDER/Day${DAY}Spec.scala
fi


