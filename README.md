# F.CSA313 Лаборатори 11 — Mutation Testing (PIT)

## 1. Оюутны мэдээлэл

- **Овог, нэр:** Батсайханы Идэрбат (Б.Идэрбат)
- **Оюутны код:** B242270075
- **Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест
- **Лаборатори:** №11 — Mutation testing
- **Үйлдлийн систем:** Debian GNU/Linux 13.7 (trixie)

### Ажлын орчин

```text
===== JAVA VERSION =====
openjdk version "21.0.12.1" 2026-08-18
OpenJDK Runtime Environment (build 21.0.12.1+1-1-deb13u1-Debian)
OpenJDK 64-Bit Server VM (build 21.0.12.1+1-1-deb13u1-Debian, mixed mode, sharing)

===== MAVEN VERSION =====
[1mApache Maven 3.9.9[m
Maven home: /usr/share/maven
Java version: 21.0.12.1, vendor: Debian, runtime: /usr/lib/jvm/java-21-openjdk-amd64
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "6.12.107+deb13-amd64", arch: "amd64", family: "unix"

===== GIT VERSION =====
git version 2.47.3
```

Ашигласан хэрэгслүүд:

- JUnit Jupiter 5.10.2
- JaCoCo 0.8.12
- PIT 1.16.1
- PIT JUnit 5 plugin 1.2.1
- Mutation operators: STRONGER

## 2. Ажлын зорилго

JaCoCo-ийн бүтцийн хамралт болон PIT-ийн mutation coverage-ийг
харьцуулж, өндөр хамралттай боловч сул assertion бүхий тестийн
багцын чанарыг үнэлэх, амьд мутантуудыг ангилан тестүүдийг
сайжруулах зорилготой.

Багшийн өгсөн starter төслийг өөрчлөлтгүйгээр 9439aaa
commit-д хадгалсан. Production код болон PIT тохиргоог
өөрчлөхгүй, зөвхөн тестийн багцыг сайжруулна.
Хэсэг C-ийн гар мутацийг туршилтын дараа буцаана.

## 3. Эхний хэмжилт

### 3.1. JUnit болон JaCoCo

Starter тестийн багц нийт 6 тестийн методтой.

| Үзүүлэлт | Covered | Missed | Нийт | Хамралт |
|---|---:|---:|---:|---:|
| Instruction | 152 | 0 | 152 | 100% |
| Line | 25 | 0 | 25 | 100% |
| Branch | 38 | 3 | 41 | 92.68% |
| Method | 4 | 0 | 4 | 100% |

JUnit: Tests run: 6, Failures: 0, Errors: 0, Skipped: 0.

Maven exit code: 0.

![JaCoCo initial coverage](screenshots/jacoco-start.png)

Нотолгоо:

- [Maven verify гаралт](results/mvn-verify-start.txt)
- [JaCoCo CSV](results/jacoco-start.csv)

### 3.2. PIT эхний хэмжилт

| Үзүүлэлт | Үр дүн |
|---|---:|
| Generated mutations | 63 |
| Killed | 17 |
| Survived | 46 |
| No coverage | 0 |
| Timed out | 0 |
| Mutation Coverage | 27% |
| Test Strength | 27% |

PIT-ийн бодит гаралт:

```text
>> Line Coverage (for mutated classes only): 25/25 (100%)
>> Generated 63 mutations Killed 17 (27%)
>> Mutations with no coverage 0. Test strength 27%
>> Ran 95 tests (1.51 tests per mutation)
```

![PIT initial report](screenshots/pit-start.png)

Нотолгоо:

- [PIT бүтэн гаралт](results/pit-start.txt)
- [Мутантуудын дэлгэрэнгүй тайлан](results/pit-start-mutants.txt)
- [Ажлын орчин](results/environment.txt)
- [Production кодын SHA-256](results/source-start.sha256)

### 3.3. Эхний ажиглалт

JaCoCo-ийн Line Coverage 100% боловч PIT-ийн Mutation Coverage
зөвхөн 27% байгаа нь кодын бүх мөрийг ажиллуулах нь зөв үр дүнг
шалгаж байгааг батлахгүйг харуулж байна.
Starter тестүүд assertNotNull болон муж шалгасан assertTrue
ашигласан тул буруу буцаах утга болон өөрчлөгдсөн нөхцөлийг
илрүүлж чадахгүй байна.
Нийт 63 мутантаас 46 нь амьд үлдсэн бөгөөд тестийн assertion
болон зааг утгын шалгалтыг сайжруулах шаардлагатай.

## 4. Хэсэг A — Амьд мутантуудын ангилал

Эхний PIT хэмжилт: 63 мутант, KILLED 17, SURVIVED 46, NO_COVERAGE 0.
Мутантын ID нь эх кодын мөр болон тухайн мөрийн мутантын дугаар юм.
Нөхцөлийг true/false болгох PIT тайлбар нь bytecode-ийн салаанд хамаардаг тул эх кодын boolean илэрхийлэлтэй заавал ижил чиглэлтэй биш.

| Мөр | Мутантын ID | Мутаци (PIT-ийн тайлбар) | Ангилал | Үндэслэл | Арга хэмжээ |
|---:|---|---|---|---|---|
| 20 | 20.3 | changed conditional boundary | Тест дутуу | 0 эсвэл 100 гэсэн хүчинтэй оноог хориглох тул бодит зан төлөв өөрчлөгдөнө. | B2: 0 -> F; 100 -> A |
| 20 | 20.4 | changed conditional boundary | Тест дутуу | 0 эсвэл 100 гэсэн хүчинтэй оноог хориглох тул бодит зан төлөв өөрчлөгдөнө. | B2: 0 -> F; 100 -> A |
| 23 | 23.1 | replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade | Тест дутуу | A биш хоосон мөр буцаасан ч assertNotNull амжилттай болно. | B1: letterGrade(95) -> A |
| 23 | 23.2 | changed conditional boundary | Тест дутуу | 90 оноонд A биш B буцаах тул equivalent биш. | B2: 90 -> A; 89.99 -> B |
| 23 | 23.3 | removed conditional - replaced comparison check with true | Тест дутуу | A салааг албадан сонгох эсвэл алгасахад A/B ангилал өөрчлөгдөнө. | B1: 95 -> A; 85 -> B |
| 23 | 23.4 | removed conditional - replaced comparison check with false | Тест дутуу | A салааг албадан сонгох эсвэл алгасахад A/B ангилал өөрчлөгдөнө. | B1: 95 -> A; 85 -> B |
| 24 | 24.1 | removed conditional - replaced comparison check with true | Тест дутуу | B салааг албадан сонгох эсвэл алгасахад B/C ангилал өөрчлөгдөнө. | B1: 85 -> B; 75 -> C |
| 24 | 24.2 | changed conditional boundary | Тест дутуу | 80 оноонд B биш C буцаах тул equivalent биш. | B2: 80 -> B; 79.99 -> C |
| 24 | 24.3 | removed conditional - replaced comparison check with false | Тест дутуу | B салааг албадан сонгох эсвэл алгасахад B/C ангилал өөрчлөгдөнө. | B1: 85 -> B; 75 -> C |
| 24 | 24.4 | replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade | Тест дутуу | B биш хоосон мөр буцаасан ч assertNotNull амжилттай болно. | B1: letterGrade(85) -> B |
| 25 | 25.1 | removed conditional - replaced comparison check with true | Тест дутуу | C салааг албадан сонгох эсвэл алгасахад C/D ангилал өөрчлөгдөнө. | B1: 75 -> C; 65 -> D |
| 25 | 25.2 | removed conditional - replaced comparison check with false | Тест дутуу | C салааг албадан сонгох эсвэл алгасахад C/D ангилал өөрчлөгдөнө. | B1: 75 -> C; 65 -> D |
| 25 | 25.3 | replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade | Тест дутуу | C биш хоосон мөр буцаасан ч assertNotNull амжилттай болно. | B1: letterGrade(75) -> C |
| 25 | 25.4 | changed conditional boundary | Тест дутуу | 70 оноонд C биш D буцаах тул equivalent биш. | B2: 70 -> C; 69.99 -> D |
| 26 | 26.1 | removed conditional - replaced comparison check with false | Тест дутуу | D салааг албадан сонгох эсвэл алгасахад D/F ангилал өөрчлөгдөнө. | B1: 65 -> D; 30 -> F |
| 26 | 26.2 | replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade | Тест дутуу | D биш хоосон мөр буцаасан ч assertNotNull амжилттай болно. | B1: letterGrade(65) -> D |
| 26 | 26.3 | removed conditional - replaced comparison check with true | Тест дутуу | D салааг албадан сонгох эсвэл алгасахад D/F ангилал өөрчлөгдөнө. | B1: 65 -> D; 30 -> F |
| 26 | 26.4 | changed conditional boundary | Тест дутуу | 60 оноонд D биш F буцаах тул equivalent биш. | B2: 60 -> D; 59.99 -> F |
| 27 | 27.1 | replaced return value with "" for mn/edu/must/sqat/ScholarshipCalculator::letterGrade | Тест дутуу | F биш хоосон мөр буцаасан ч assertNotNull амжилттай болно. | B1: letterGrade(30) -> F |
| 36 | 36.1 | Changed switch default to be first case | Тест дутуу (урьдчилсан) | Default чиглэл өөрчлөгдсөн тул F-ийн голч буруу болох боломжтой; Java String switch-ийн bytecode дээр equivalent байх эсэхийг B1/B2 үр дүнгээр нягтална. | B1: gpa([40]) -> 0.0; B2: F дангаар; үлдвэл bytecode шинжилнэ |
| 38 | 38.1 | Replaced double addition with subtraction | Тест дутуу | B-ийн 3 оноог хасвал [95,85]-ийн голч 3.5 биш 0.5 болох ч сул мужийн шалгалтыг давна. | B1: gpa([95,85]) -> 3.5 |
| 40 | 40.1 | Replaced double addition with subtraction | Тест дутуу | D-ийн 1 оноог хасвал [75,65]-ийн голч 1.5 биш 0.5 болох ч сул мужийн шалгалтыг давна. | B1: gpa([75,65]) -> 1.5 |
| 44 | 44.1 | replaced double return with 0.0d for mn/edu/must/sqat/ScholarshipCalculator::gpa | Тест дутуу | Эерэг голчийн оронд 0.0 буцаасан ч 0-4 мужийн assertion давна. | B1: gpa([95,85]) -> 3.5 |
| 48 | 48.1 | changed conditional boundary | Тест дутуу | GPA 0 эсвэл кредит 0 гэсэн хүчинтэй заагийг буруу хориглож exception үүсгэнэ. | B2: (0,12,false) -> 0; (3.1,0,false) -> 50 |
| 48 | 48.4 | changed conditional boundary | Тест дутуу | GPA 0 эсвэл кредит 0 гэсэн хүчинтэй заагийг буруу хориглож exception үүсгэнэ. | B2: (0,12,false) -> 0; (3.1,0,false) -> 50 |
| 48 | 48.6 | removed conditional - replaced comparison check with true | Тест дутуу | Сөрөг GPA шалгах нөхцөл алгасагдвал хүчин төгөлдөр бус оролт exception үүсгэхгүй. | B2: (-0.01,12,false) -> IllegalArgumentException |
| 51 | 51.1 | removed conditional - replaced equality check with false | Тест дутуу | Сахилгын зөрчлийн нөхцөлийг албадан өөрчилбөл тэтгэлэг авах эрх өөрчлөгдөнө. | B1: (4.0,20,true) -> 0; (3.9,16,false) -> 100 |
| 51 | 51.2 | removed conditional - replaced equality check with true | Тест дутуу | Сахилгын зөрчлийн нөхцөлийг албадан өөрчилбөл тэтгэлэг авах эрх өөрчлөгдөнө. | B1: (4.0,20,true) -> 0; (3.9,16,false) -> 100 |
| 52 | 52.1 | replaced int return with 0 for mn/edu/must/sqat/ScholarshipCalculator::scholarship | Тест дутуу | 100 хувийн оронд 0 буцаасан ч 0-100 мужийн assertion давна. | B1: (3.9,16,false) -> 100 |
| 52 | 52.2 | removed conditional - replaced comparison check with true | Тест дутуу | 100 хувийн нөхцөлийг албадан сонгох эсвэл алгасахад тэтгэлгийн бодит хэмжээ өөрчлөгдөнө. | B1: (3.9,16,false), (3.5,13,false); B2: (3.8,15,false) -> 100; (3.79,15,false) -> 70; (3.8,14,false) -> 70 |
| 52 | 52.3 | removed conditional - replaced comparison check with false | Тест дутуу | 100 хувийн нөхцөлийг албадан сонгох эсвэл алгасахад тэтгэлгийн бодит хэмжээ өөрчлөгдөнө. | B1: (3.9,16,false), (3.5,13,false); B2: (3.8,15,false) -> 100; (3.79,15,false) -> 70; (3.8,14,false) -> 70 |
| 52 | 52.4 | changed conditional boundary | Тест дутуу | 100 хувийн эрхийн зааг дээр тэнцүү утгыг хасахад бодит тэтгэлэг багасна. | B2: (3.8,15,false) -> 100; (3.79,15,false) -> 70; (3.8,14,false) -> 70 |
| 52 | 52.5 | removed conditional - replaced comparison check with false | Тест дутуу | 100 хувийн нөхцөлийг албадан сонгох эсвэл алгасахад тэтгэлгийн бодит хэмжээ өөрчлөгдөнө. | B1: (3.9,16,false), (3.5,13,false); B2: (3.8,15,false) -> 100; (3.79,15,false) -> 70; (3.8,14,false) -> 70 |
| 52 | 52.6 | changed conditional boundary | Тест дутуу | 100 хувийн эрхийн зааг дээр тэнцүү утгыг хасахад бодит тэтгэлэг багасна. | B2: (3.8,15,false) -> 100; (3.79,15,false) -> 70; (3.8,14,false) -> 70 |
| 52 | 52.7 | removed conditional - replaced comparison check with true | Тест дутуу | 100 хувийн нөхцөлийг албадан сонгох эсвэл алгасахад тэтгэлгийн бодит хэмжээ өөрчлөгдөнө. | B1: (3.9,16,false), (3.5,13,false); B2: (3.8,15,false) -> 100; (3.79,15,false) -> 70; (3.8,14,false) -> 70 |
| 53 | 53.1 | removed conditional - replaced comparison check with false | Тест дутуу | 70 хувийн нөхцөлийг албадан сонгох эсвэл алгасахад тэтгэлгийн бодит хэмжээ өөрчлөгдөнө. | B1: (3.5,13,false), (3.1,5,false); B2: (3.4,12,false) -> 70; (3.39,12,false) -> 50; (3.4,11,false) -> 50 |
| 53 | 53.2 | changed conditional boundary | Тест дутуу | 70 хувийн эрхийн зааг дээр тэнцүү утгыг хасахад бодит тэтгэлэг багасна. | B2: (3.4,12,false) -> 70; (3.39,12,false) -> 50; (3.4,11,false) -> 50 |
| 53 | 53.3 | replaced int return with 0 for mn/edu/must/sqat/ScholarshipCalculator::scholarship | Тест дутуу | 70 хувийн оронд 0 буцаасан ч 0-100 мужийн assertion давна. | B1: (3.5,13,false) -> 70 |
| 53 | 53.4 | removed conditional - replaced comparison check with true | Тест дутуу | 70 хувийн нөхцөлийг албадан сонгох эсвэл алгасахад тэтгэлгийн бодит хэмжээ өөрчлөгдөнө. | B1: (3.5,13,false), (3.1,5,false); B2: (3.4,12,false) -> 70; (3.39,12,false) -> 50; (3.4,11,false) -> 50 |
| 53 | 53.5 | removed conditional - replaced comparison check with true | Тест дутуу | 70 хувийн нөхцөлийг албадан сонгох эсвэл алгасахад тэтгэлгийн бодит хэмжээ өөрчлөгдөнө. | B1: (3.5,13,false), (3.1,5,false); B2: (3.4,12,false) -> 70; (3.39,12,false) -> 50; (3.4,11,false) -> 50 |
| 53 | 53.6 | changed conditional boundary | Тест дутуу | 70 хувийн эрхийн зааг дээр тэнцүү утгыг хасахад бодит тэтгэлэг багасна. | B2: (3.4,12,false) -> 70; (3.39,12,false) -> 50; (3.4,11,false) -> 50 |
| 53 | 53.7 | removed conditional - replaced comparison check with false | Тест дутуу | 70 хувийн нөхцөлийг албадан сонгох эсвэл алгасахад тэтгэлгийн бодит хэмжээ өөрчлөгдөнө. | B1: (3.5,13,false), (3.1,5,false); B2: (3.4,12,false) -> 70; (3.39,12,false) -> 50; (3.4,11,false) -> 50 |
| 54 | 54.1 | replaced int return with 0 for mn/edu/must/sqat/ScholarshipCalculator::scholarship | Тест дутуу | 50 хувийн оронд 0 буцаасан ч 0-100 мужийн assertion давна. | B1: (3.1,5,false) -> 50 |
| 54 | 54.2 | changed conditional boundary | Тест дутуу | 50 хувийн эрхийн зааг дээр тэнцүү утгыг хасахад бодит тэтгэлэг багасна. | B2: (3.0,0,false) -> 50; (2.99,0,false) -> 0 |
| 54 | 54.3 | removed conditional - replaced comparison check with true | Тест дутуу | 50 хувийн нөхцөлийг албадан сонгох эсвэл алгасахад тэтгэлгийн бодит хэмжээ өөрчлөгдөнө. | B1: (3.1,5,false), (2.0,1,false); B2: (3.0,0,false) -> 50; (2.99,0,false) -> 0 |
| 54 | 54.4 | removed conditional - replaced comparison check with false | Тест дутуу | 50 хувийн нөхцөлийг албадан сонгох эсвэл алгасахад тэтгэлгийн бодит хэмжээ өөрчлөгдөнө. | B1: (3.1,5,false), (2.0,1,false); B2: (3.0,0,false) -> 50; (2.99,0,false) -> 0 |

### 4.1. Нэгтгэл

| Мутацийн төрөл | SURVIVED |
|---|---:|
| Removed comparison conditional | 19 |
| Removed equality conditional | 2 |
| Changed conditional boundary | 13 |
| Empty object return | 5 |
| Primitive return | 4 |
| Switch default | 1 |
| Math operation | 2 |
| **Нийт** | **46** |

45 мутантын бодит зан төлөв өөрчлөгдөх үндэслэл тодорхой; 36.1-ийг тест дутуу гэсэн урьдчилсан ангиллаар бүртгэж, B1/B2 хэмжилтээр баталгаажуулна. Equivalent мутант гэж зөвхөн тест амжилттай үлдсэн шалтгаанаар ангилахгүй.

[Ангиллын автомат шалгалт](results/part-A-validation.txt)

## 5. Хэсэг B — Тестүүдийг сайжруулах

### 5.1. B1 — Assertion-уудыг хүчтэй болгох

Starter-ийн 5 assertNotNull, 8 assertTrue assertion-ийг
нийт 13 assertEquals assertion-оор сольсон.
6 assertThrows assertion болон тестийн оролтуудыг хэвээр үлдээсэн.

| Үзүүлэлт | Starter | B1 |
|---|---:|---:|
| JUnit tests | 6 | 6 |
| Line Coverage | 25/25 (100%) | 25/25 (100%) |
| Branch Coverage | 38/41 | 38/41 |
| Generated mutations | 63 | 63 |
| Killed | 17 | 45 |
| Survived | 46 | 18 |
| No coverage | 0 | 0 |
| Mutation Coverage | 27% | 71% |
| Test Strength | 27% | 71% |

PIT-ийн бодит гаралт:

    >> Generated 63 mutations Killed 45 (71%)
    >> Mutations with no coverage 0. Test strength 71%

![PIT B1 report](screenshots/pit-B1.png)

B1-ийн үр дүнд нэмэлт 28 мутант устаж, mutation coverage
44 процентын пунктээр өссөн боловч JaCoCo хамралт өөрчлөгдөөгүй.
Энэ нь assertion-ийн чанар нь кодын хамралтаас тусдаа
тестийн чанарын чухал үзүүлэлт болохыг баталж байна.

Үлдсэн 18 мутантаас 13 нь Conditional Boundary,
5 нь Remove Conditional ORDER_IF төрөлтэй байна.

A хэсгийн 36.1 Switch мутант B1 дээр KILLED болсон тул
equivalent биш, тест дутуу байсан нь батлагдсан.

Нотолгоо:

- [B1 PIT гаралт](results/pit-B1.txt)
- [B1 мутантын тайлан](results/pit-B1-mutants.txt)
- [B1 Maven verify](results/mvn-verify-B1.txt)
- [B1 JaCoCo CSV](results/jacoco-B1.csv)

### 5.2. B2 — Зааг утгын тестүүд

B1-ийн 6 тестийг хэвээр хадгалж, ScholarshipBoundaryTest
класст 12 шинэ тестийн метод нэмсэн.

| Шалгах нөхцөл | Оролт | Хүлээгдэж буй үр дүн |
|---|---|---|
| A зааг | 90 / 89.99 | A / B |
| B зааг | 80 / 79.99 | B / C |
| C зааг | 70 / 69.99 | C / D |
| D зааг | 60 / 59.99 | D / F |
| Онооны хязгаар | 0 / 100 | F / A |
| Хүчингүй оноо | -0.01 / 100.01 | Exception |
| GPA A, B, C, D, F | 95, 85, 75, 65, 30 тус бүр | 4, 3, 2, 1, 0 |
| Холимог GPA | [90,80,70,60,0] | 2.0 |
| 100 хувийн зааг | GPA 3.8, credits 15 | 100 |
| GPA заагийн өмнө | GPA 3.79, credits 15 | 70 |
| Кредитийн заагийн өмнө | GPA 3.9, credits 14 | 70 |
| 70 хувийн зааг | GPA 3.4, credits 12 | 70 |
| GPA заагийн өмнө | GPA 3.39, credits 12 | 50 |
| Кредитийн заагийн өмнө | GPA 3.5, credits 11 | 50 |
| 50 хувийн зааг | GPA 3.0 / 2.99, credits 10 | 50 / 0 |
| GPA доод хязгаар | GPA 0, credits 12 | 0 |
| GPA дээд хязгаар | GPA 4, credits 15 | 100 |
| Кредитийн доод хязгаар | GPA 3.0, credits 0 | 50 |
| Хүчингүй GPA | -0.01 / 4.01 | Exception |
| Хүчингүй кредит | -1 | Exception |
| Сахилгын зөрчил | GPA 4, credits 20, true | 0 |

GPA болон кредитийн нөхцөлийг бие даан шалгаснаар
нөхцөлийг албадан өөрчилсөн мутантуудыг илрүүлсэн.
Яг зааг утгуудыг шалгаснаар conditional boundary
мутантууд бүгд KILLED болсон.

### 5.3. Гурван хэмжилтийн харьцуулалт

| Үзүүлэлт | Starter | B1 | B2 |
|---|---:|---:|---:|
| JUnit tests | 6 | 6 | 18 |
| Instruction Coverage | 152/152 | 152/152 | 152/152 |
| Line Coverage | 25/25 | 25/25 | 25/25 |
| Branch Coverage | 38/41 | 38/41 | 41/41 |
| Generated mutations | 63 | 63 | 63 |
| Killed | 17 | 45 | 63 |
| Survived | 46 | 18 | 0 |
| No coverage | 0 | 0 | 0 |
| Mutation Coverage | 27% | 71% | 100% |
| Test Strength | 27% | 71% | 100% |
| Maven exit code | 0 | 0 | 0 |

Starter-аас B1 хүртэл 28, B1-ээс B2 хүртэл
18 мутант нэмж устгасан.

PIT-ийн тайланд харуулсан бүхэл хувиар mutation coverage
27%-аас 71%, дараа нь 100% болж, нийт 73 процентын
пунктээр өссөн.

B2-ийн бодит PIT гаралт:

    >> Line Coverage (for mutated classes only): 25/25 (100%)
    >> Generated 63 mutations Killed 63 (100%)
    >> Mutations with no coverage 0. Test strength 100%

JUnit: Tests run: 18, Failures: 0, Errors: 0, Skipped: 0.

Mutation Coverage >= 85% шаардлагыг бүрэн хангасан.

![Final PIT report](screenshots/pit-B2.png)

![Final JaCoCo report](screenshots/jacoco-B2.png)

### 5.4. Мутацийн төрлөөр харьцуулсан үр дүн

| Mutation operator | Generated | Starter Killed | B1 Killed | B2 Killed |
|---|---:|---:|---:|---:|
| Remove Conditional ORDER_ELSE | 14 | 5 | 14 | 14 |
| Primitive Returns | 4 | 0 | 4 | 4 |
| Conditional Boundary | 14 | 1 | 1 | 14 |
| Switch | 1 | 0 | 1 | 1 |
| Remove Conditional EQUAL_ELSE | 3 | 2 | 3 | 3 |
| Remove Conditional ORDER_IF | 14 | 4 | 9 | 14 |
| Math | 5 | 3 | 5 | 5 |
| Empty Returns | 5 | 0 | 5 | 5 |
| Remove Conditional EQUAL_IF | 3 | 2 | 3 | 3 |
| Нийт | 63 | 17 | 45 | 63 |

### 5.5. A хэсгийн ангиллын эцсийн баталгаажуулалт

- Анхны SURVIVED мутант: 46.
- Тест дутуу гэж батлагдсан: 46.
- PIT-ийн үүсгэсэн equivalent мутант: 0.
- Эцсийн SURVIVED: 0.

36.1 Switch мутант B1 дээр KILLED болсон тул
урьдчилсан ангилал батлагдсан.

Production код, PIT-ийн хувилбар, STRONGER операторууд
болон pom.xml тохиргоог өөрчлөхгүйгээр 100%-д хүрсэн.

Нотолгоо:

- [Starter PIT](results/pit-start.txt)
- [B1 PIT](results/pit-B1.txt)
- [B2 PIT](results/pit-B2.txt)
- [B2 Maven verify](results/mvn-verify-B2.txt)
- [B2 JaCoCo CSV](results/jacoco-B2.csv)

## 6. Хэсэг C — PIT-гүйгээр гар мутаци хийх

### 6.1. Conditional boundary мутаци

ScholarshipCalculator.java файлын 52-р мөрийн
нөхцөлийг гараар түр өөрчилсөн.

Original:

    if (gpa >= 3.8 && credits >= 15) return 100;

Mutant:

    if (gpa > 3.8 && credits >= 15) return 100;

Мутацитай код дээр mvn test ажиллуулсан.

| Үзүүлэлт | Үр дүн |
|---|---|
| Тестийн класс | ScholarshipBoundaryTest |
| Тестийн метод | scholarship_gpa38AndCredits15_returns100 |
| Тестийн мөр | 61 |
| Оролт | GPA 3.8, credits 15, false |
| Expected | 100 |
| Actual | 70 |
| Tests run | 18 |
| Failures | 1 |
| Errors | 0 |
| Skipped | 0 |
| Maven exit code | 1 |
| Build | BUILD FAILURE |

Бодит алдааны гаралт:

    org.opentest4j.AssertionFailedError: expected: <100> but was: <70>

    ScholarshipBoundaryTest.scholarship_gpa38AndCredits15_returns100:61 expected: <100> but was: <70>

    Tests run: 18, Failures: 1, Errors: 0, Skipped: 0

    Maven exit code: 1

GPA яг 3.8, кредит 15 үед анхны код 100 хувийн
тэтгэлэг олгоно. Харин мутантын хатуу их нөхцөл
биелэхгүй тул дараагийн нөхцөлөөр 70 хувь буцаана.

B2-ийн зааг утгын тест энэ зөрүүг assertEquals
ашиглан илрүүлсэн учраас гар мутант KILLED болсон.

### 6.2. Production кодыг сэргээх

Туршилтын дараа git restore ашиглан production
кодыг анхны төлөвт бүрэн сэргээсэн.

| Туршилт | Tests | Failures | Errors | Exit code |
|---|---:|---:|---:|---:|
| B2 original | 18 | 0 | 0 | 0 |
| Manual mutant | 18 | 1 | 0 | 1 |
| Restored original | 18 | 0 | 0 | 0 |

Сэргээсэн код дээр mvn clean verify амжилттай
ажиллаж, бүх 18 тест PASS болсон.

SHA-256 шалгалт OK бөгөөд Starter commit-той
харьцуулахад src/main, pom.xml болон .gitignore
өөрчлөгдөөгүй.

Мутацитай production кодыг commit хийгээгүй.

Нотолгоо:

- [Manual mutant log](results/mvn-test-manual-mutant.txt)
- [Restored original log](results/mvn-verify-restored.txt)
- [Source SHA-256](results/source-start.sha256)

### 6.3. Өөрийн зохиосон equivalent мутант

ScholarshipCalculator.java файлын 48-р мөр:

Original:

    credits < 0

Equivalent mutant:

    credits <= -1

| Credits | Original | Equivalent |
|---:|---|---|
| -100 | true | true |
| -2 | true | true |
| -1 | true | true |
| 0 | false | false |
| 1 | false | false |
| 15 | false | false |

Үндэслэл:

Credits нь Java-ийн int төрөлтэй бөгөөд -1 болон 0-ийн
хооронд бүхэл тоо байхгүй тул дээрх хоёр нөхцөл бүх
боломжит int оролтод ижил утгатай.
Иймээс методын буцаах утга болон exception үүсэх
нөхцөл өөрчлөгдөхгүй учраас зан төлөв шалгах ямар ч
тест энэ мутантыг анхны кодоос ялгах боломжгүй.

Энэ нь өөрийн зохиосон equivalent mutant-ийн онолын
жишээ бөгөөд PIT-ийн үүсгэсэн 63 мутантад хамаарахгүй.
Уг өөрчлөлтийг production кодод хадгалаагүй.

## 7. Дүгнэлт

Энэхүү лабораторийн ажлаар кодын хамралт болон
mutation score нь тестийн чанарыг ялгаатай
өнцгөөс хэмждэг болохыг туршилтаар баталсан.
Starter тестийн Line Coverage 100%, Branch Coverage
38/41 байсан боловч 63 мутантаас зөвхөн 17-г
илрүүлж, Mutation Coverage 27% гарсан.
B1 хэсэгт шинэ оролт нэмэлгүйгээр 13 сул assertion-ийг
яг утгын assertion болгосноор mutation coverage
71% болж өссөн.
B2 хэсэгт зааг утга, оролтын хязгаар болон нөхцөл
бүрийг шалгах тест нэмснээр Branch Coverage 100%,
Mutation Coverage 100%, Test Strength 100% болсон.
Гар мутацийн туршилтаар GPA 3.8 гэсэн зааг дээр
100 хувийн оронд 70 хувь буцаах алдааг тест
илрүүлж чадсаныг баталгаажуулсан.
Equivalent мутант нь анхны кодтой ижил зан төлөвтэй
учраас түүнийг устгах тест зохиох боломжгүй болохыг
бүхэл тооны нөхцөлийн жишээгээр тайлбарласан.
AI-аар үүсгэсэн тест өндөр хамралттай байсан ч
assertion сул, зааг утга дутуу эсвэл буруу oracle
ашигласан байж болох тул mutation testing-ээр
чанарыг нь давхар шалгах шаардлагатай.
Иймээс code coverage, mutation score болон
спецификацид тулгуурласан тестийн зохиомжийг
хамтад нь ашиглах нь тестийн найдвартай байдлыг
дээшлүүлэх боловч 100% mutation score нь бүх
боломжит алдаа байхгүйг дангаараа батлахгүй.
