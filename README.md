# Java Calculator & Data Structure Visualizer

โปรเจกต์นี้เป็นแอปพลิเคชัน Java Desktop (Swing) ที่รวบรวมเครื่องมือสำหรับการเรียนรู้และทดสอบโครงสร้างข้อมูล (Data Structures) พื้นฐาน และเครื่องคิดเลขทางคณิตศาสตร์

## 📂 ภาพรวมโปรเจกต์

โปรเจกต์ประกอบด้วย 2 โมดูลหลัก:

### 1. Data Structure Visualizer (`Main.java`)
เครื่องมือสำหรับจำลองการทำงานของโครงสร้างข้อมูล 3 ประเภท ได้แก่ List, Stack และ Queue ผ่านหน้าจอ GUI แบบ Tab
* **Input**: รับค่าตัวเลขจำนวนเต็ม (คั่นด้วยจุลภาค)
* **Features**:
    * **List**: แสดงรายการข้อมูล พร้อมวิเคราะห์ค่าสถิติ (จำนวนข้อมูล, ค่าเฉลี่ย, ค่าสูงสุด, ค่าต่ำสุด)
    * **Stack**: จำลองการทำงานแบบ LIFO (Last-In, First-Out) สามารถกด Push/Pop และดูสถานะของ Stack ได้
    * **Queue**: จำลองการทำงานแบบ FIFO (First-In, First-Out) สามารถกด Enqueue/Dequeue และดูสถานะของ Queue ได้

### 2. Stack & Queue Calculator (`CalculatorGUI.java`)
เครื่องคิดเลขที่มีหน้าตาการใช้งาน (GUI) แบบมาตรฐาน แต่ใช้โครงสร้างข้อมูลเบื้องหลังในการทำงาน
* **Calculation**: คำนวณนิพจน์ทางคณิตศาสตร์ (+, -, *, /) โดยรองรับลำดับความสำคัญของเครื่องหมาย (Order of Operations) โดยใช้ Stack ในการประมวลผล
* **History**:
    * เก็บผลลัพธ์การคำนวณลงใน **Stack**
    * เก็บประวัติสมการและผลลัพธ์ลงใน **Queue**

## 🛠 ความต้องการระบบ (Requirements)

* **Java Development Kit (JDK)**: เวอร์ชั่น 8 ขึ้นไป (เนื่องจากมีการใช้ Lambda expressions)

## 🚀 วิธีการติดตั้งและใช้งาน

1.  **คอมไพล์โค้ด (Compile)**
    เปิด Terminal หรือ Command Prompt ในโฟลเดอร์ของโปรเจกต์และรันคำสั่ง:
    ```bash
    javac *.java
    ```

2.  **การรันโปรแกรมจำลองโครงสร้างข้อมูล (Data Structure Visualizer)**
    ```bash
    java Main
    ```
    * เมื่อโปรแกรมเปิดขึ้นมา ให้กรอกตัวเลขในช่อง "ข้อมูลนำเข้า" (เช่น `10, 20, 30, 40`) แล้วกด "เพิ่มข้อมูล"
    * เลือก Tab ด้านขวาเพื่อดูผลลัพธ์และการทำงานของแต่ละโครงสร้างข้อมูล

3.  **การรันโปรแกรมเครื่องคิดเลข (Calculator)**
    ```bash
    java CalculatorGUI
    ```
    * ใช้งานเหมือนเครื่องคิดเลขปกติ
    * กดปุ่ม **Stack**, **Queue**, หรือ **History** เพื่อดูข้อมูลที่ถูกเก็บไว้ในโครงสร้างข้อมูลเบื้องหลัง

## 📁 โครงสร้างไฟล์

* `Main.java`: จุดเริ่มต้นของโปรแกรม Data Structure Visualizer และเป็นที่ตั้งของคลาส `DataStructureGUI`
* `CalculatorGUI.java`: โค้ดหลักของโปรแกรมเครื่องคิดเลข (แยกทำงานอิสระ)
* `CustomList.java`: คลาสจัดการข้อมูลแบบ List พร้อมฟังก์ชันคำนวณค่าทางสถิติ (Min, Max, Avg)
* `CustomStack.java`: คลาส Wrapper สำหรับ `java.util.Stack` เพื่อปรับแต่งการแสดงผล
* `CustomQueue.java`: คลาส Wrapper สำหรับ `java.util.LinkedList` เพื่อจำลองพฤติกรรม Queue

## ✍️ ผู้พัฒนา

* [@Clumsyz1](https://github.com/Clumsyz1)

หากพบปัญหาหรือข้อเสนอแนะ สามารถเปิด Issue หรือ Pull Request ได้เลย 🙌
