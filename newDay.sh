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
CODE_FILE="${CODE_FOLDER}/Day${DAY}.scala"
DESC_FILE="${CODE_FOLDER}/Day${DAY}.txt"
if [ -e $CODE_FILE ]; then
  echo "WARN: Code file already exists for this day"
else
  mkdir $CODE_FOLDER
  cp src/main/scala/aoc/DayX/DayX.scala $CODE_FILE
  sed -i '' "s/DayX/Day${DAY}/g" $CODE_FILE
fi

if [ -e $DESC_FILE ]; then
  echo "WARN: Description file already exists for this day"
else
  cp src/main/scala/aoc/DayX/DayX.txt $DESC_FILE
fi

TEST_FOLDER="src/test/scala/aoc/Day${DAY}"
TEST_FILE="$TEST_FOLDER/Day${DAY}Spec.scala"
if [ -e $TEST_FILE ]; then
  echo "WARN: Test File already exists for this day"
else
  mkdir $TEST_FOLDER
  cp src/test/scala/aoc/DayX/DayXSpec.scala $TEST_FILE
    sed -i '' "s/DayX/Day${DAY}/g" $TEST_FILE
    sed -i '' "s/dayX/day${DAY}/g" $TEST_FILE
fi

APP_FILE="src/main/scala/App.scala"
if grep -q "Day${DAY}" $APP_FILE; then
  echo "Already updated app file"
else
  sed -i '' "/import aoc\.DayX\.DayX/i\\
import aoc.Day${DAY}.Day${DAY}
  " "$APP_FILE"
  sed -i '' "/case X => DayX()/i\\
      case ${DAY} => Day${DAY}().run()
    " "$APP_FILE"
fi


