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
