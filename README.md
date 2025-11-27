# FakerAPI Automation Tests

Automated API testing project for [FakerAPI](https://fakerapi.it/en) using Java, Rest-Assured, and TestNG.

---

## Deskripsi Proyek

Proyek ini berisi skrip automated test untuk menguji endpoint FakerAPI yang menyediakan data palsu (fake data) untuk berbagai tipe data, seperti kartu kredit, user, produk, dan lainnya. Test case dibuat untuk memvalidasi response API, struktur data, status code, dan berbagai skenario positif serta negatif.

---

## Teknologi & Tools

- Java 17
- Maven sebagai build tool
- [Rest-Assured](https://rest-assured.io/) 5.4.0 untuk testing API
- [TestNG](https://testng.org/) 7.9.0 sebagai framework testing
- [SLF4J Simple Logger](https://www.slf4j.org/) 2.0.9 untuk logging selama test

---

## Struktur Proyek

fakerapi-tests-v2/
├── pom.xml # konfigurasi Maven dan dependencies
├── src/
│ └── test/
│ └── java/ # kode automated test dengan TestNG dan Rest-Assured
└── README.md # dokumentasi proyek

## Setup dan Cara Menjalankan

1. **Clone repository**

   ```bash
   git clone <repository-url>
   cd fakerapi-tests-v2

2. **Jalankan test dengan Maven**
    mvn clean test

3. **Lihat Hasil Test**
    target/surefire-reports