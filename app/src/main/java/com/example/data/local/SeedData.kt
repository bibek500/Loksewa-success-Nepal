package com.example.data.local

object SeedData {

    val categories = listOf(
        CategoryEntity(
            id = "nayab_subba",
            nameEn = "Nayab Subba",
            nameNe = "नायब सुब्बा",
            descriptionEn = "Non-Gazetted First Class civil service exam prep",
            descriptionNe = "राजपत्र अनंकित प्रथम श्रेणी तयारी",
            iconKey = "badge",
            colorHex = 0xFF1D4ED8
        ),
        CategoryEntity(
            id = "kharidar",
            nameEn = "Kharidar",
            nameNe = "खरिदार",
            descriptionEn = "Non-Gazetted Second Class PSC examination",
            descriptionNe = "राजपत्र अनंकित द्वितीय श्रेणी तयारी",
            iconKey = "work",
            colorHex = 0xFF0284C7
        ),
        CategoryEntity(
            id = "shakha_adhikrit",
            nameEn = "Shakha Adhikrit",
            nameNe = "शाखा अधिकृत",
            descriptionEn = "Gazetted Third Class Officer exam preparation",
            descriptionNe = "राजपत्रांकित तृतीय श्रेणी अधिकृत तयारी",
            iconKey = "shield",
            colorHex = 0xFF0A2540
        ),
        CategoryEntity(
            id = "computer_operator",
            nameEn = "Computer Operator",
            nameNe = "कम्प्युटर अपरेटर",
            descriptionEn = "IT, DBMS, Networking, MS Office & Hardware",
            descriptionNe = "सूचना प्रविधि, नेटवर्किङ तथा डेटाबेस",
            iconKey = "computer",
            colorHex = 0xFF4F46E5
        ),
        CategoryEntity(
            id = "nrb",
            nameEn = "Nepal Rastra Bank",
            nameNe = "नेपाल राष्ट्र बैंक",
            descriptionEn = "Banking, Monetary Policy, Economics & Accounts",
            descriptionNe = "बैंकिङ, मौद्रिक नीति तथा अर्थशास्त्र",
            iconKey = "account_balance",
            colorHex = 0xFF0D9488
        ),
        CategoryEntity(
            id = "pradesh_loksewa",
            nameEn = "Pradesh Loksewa",
            nameNe = "प्रदेश लोकसेवा",
            descriptionEn = "Provincial Public Service Commission exams",
            descriptionNe = "सबै ७ प्रदेश लोकसेवा आयोग परीक्षा",
            iconKey = "map",
            colorHex = 0xFFD97706
        ),
        CategoryEntity(
            id = "local_level",
            nameEn = "Local Level Exams",
            nameNe = "स्थानीय तह परीक्षा",
            descriptionEn = "Municipalities, Rural Municipalities & Ward level",
            descriptionNe = "नगरपालिका तथा गाउँपालिका स्तरीय परीक्षा",
            iconKey = "location_city",
            colorHex = 0xFF7C3AED
        ),
        CategoryEntity(
            id = "other_govt",
            nameEn = "Other Govt Exams",
            nameNe = "अन्य सरकारी सेवा",
            descriptionEn = "Nepal Police, NEA, NTC, Rastriya Banijya Bank",
            descriptionNe = "नेपाल प्रहरी, विद्युत प्राधिकरण, संस्थान",
            iconKey = "assured_workload",
            colorHex = 0xFFDC2626
        ),
    )

    val questions = listOf(
        // Constitution of Nepal
        QuestionEntity(
            categoryId = "nayab_subba",
            subject = "Constitution",
            questionEn = "When was the current Constitution of Nepal promulgated?",
            questionNe = "नेपालको वर्तमान संविधान कहिले जारी भएको हो?",
            optionAEn = "3 Ashoj 2072 BS", optionBEn = "15 Jestha 2065 BS", optionCEn = "11 Baisakh 2063 BS", optionDEn = "1 Magh 2063 BS",
            optionANe = "२०७२ असोज ३", optionBNe = "२०६५ जेठ १५", optionCNe = "२०६३ वैशाख ११", optionDNe = "२०६३ माघ १",
            correctIndex = 0,
            explanationEn = "The Constitution of Nepal was promulgated on 3 Ashoj 2072 BS (20 September 2015) by the Constituent Assembly.",
            explanationNe = "नेपालको संविधान संविधानसभाबाट वि.सं. २०७२ असोज ३ गते जारी भएको हो।",
            year = "2080",
            examTag = "Nayab Subba First Paper"
        ),
        QuestionEntity(
            categoryId = "shakha_adhikrit",
            subject = "Constitution",
            questionEn = "How many Parts, Articles, and Schedules does the Constitution of Nepal contain?",
            questionNe = "नेपालको संविधानमा कति भाग, धारा र अनुसूची रहेका छन्?",
            optionAEn = "34 Parts, 306 Articles, 8 Schedules", optionBEn = "35 Parts, 308 Articles, 9 Schedules", optionCEn = "36 Parts, 310 Articles, 9 Schedules", optionDEn = "35 Parts, 305 Articles, 10 Schedules",
            optionANe = "३४ भाग, ३०६ धारा, ८ अनुसूची", optionBNe = "३५ भाग, ३०८ धारा, ९ अनुसूची", optionCNe = "३६ भाग, ३१० धारा, ९ अनुसूची", optionDNe = "३५ भाग, ३०५ धारा, १० अनुसूची",
            correctIndex = 1,
            explanationEn = "The Constitution of Nepal consists of 35 Parts, 308 Articles, and 9 Schedules.",
            explanationNe = "नेपालको संविधानमा ३५ भाग, ३०८ धारा र ९ अनुसूची रहेका छन्।",
            year = "2079",
            examTag = "Shakha Adhikrit"
        ),
        QuestionEntity(
            categoryId = "kharidar",
            subject = "Constitution",
            questionEn = "How many Fundamental Rights are guaranteed in Part 3 of the Constitution of Nepal?",
            questionNe = "नेपालको संविधानको भाग ३ मा कतिवटा मौलिक हकको व्यवस्था गरिएको छ?",
            optionAEn = "29", optionBEn = "30", optionCEn = "31", optionDEn = "32",
            optionANe = "२९", optionBNe = "३०", optionCNe = "३१", optionDNe = "३२",
            correctIndex = 2,
            explanationEn = "Articles 16 to 46 guarantee 31 Fundamental Rights (मौलिक हक) to citizens of Nepal.",
            explanationNe = "धारा १६ देखि धारा ४६ सम्म ३१ वटा मौलिक हकको व्यवस्था गरिएको छ।",
            year = "2081",
            examTag = "Kharidar"
        ),
        QuestionEntity(
            categoryId = "local_level",
            subject = "Constitution",
            questionEn = "Which Schedule of the Constitution lists the Exclusive Powers of Local Levels?",
            questionNe = "स्थानीय तहको एकल अधिकार संविधानको कुन अनुसूचीमा उल्लेख छ?",
            optionAEn = "Schedule 5", optionBEn = "Schedule 6", optionCEn = "Schedule 8", optionDEn = "Schedule 9",
            optionANe = "अनुसूची ५", optionBNe = "अनुसूची ६", optionCNe = "अनुसूची ८", optionDNe = "अनुसूची ९",
            correctIndex = 2,
            explanationEn = "Schedule 8 lists the 22 exclusive powers of Local Levels (स्थानीय तहको अधिकार सूची).",
            explanationNe = "अनुसूची ८ मा स्थानीय तहको २२ वटा एकल अधिकारहरूको सूची उल्लेख गरिएको छ।",
            year = "2080",
            examTag = "Local Level"
        ),
        QuestionEntity(
            categoryId = "pradesh_loksewa",
            subject = "Constitution",
            questionEn = "What is the minimum age to be elected as a member of the House of Representatives in Nepal?",
            questionNe = "प्रतिनिधिसभाको सदस्य पदमा निर्वाचित हुन न्यूनतम उमेर कति हुनुपर्छ?",
            optionAEn = "21 years", optionBEn = "25 years", optionCEn = "30 years", optionDEn = "35 years",
            optionANe = "२१ वर्ष", optionBNe = "२५ वर्ष", optionCNe = "३० वर्ष", optionDNe = "३५ वर्ष",
            correctIndex = 1,
            explanationEn = "Under Article 87, a candidate must have completed 25 years for House of Representatives and 35 years for National Assembly.",
            explanationNe = "धारा ८७ अनुसार प्रतिनिधिसभाको सदस्यका लागि २५ वर्ष र राष्ट्रियसभाका लागि ३५ वर्ष उमेर पूरा भएको हुनुपर्छ।",
            year = "2079",
            examTag = "Pradesh Loksewa"
        ),

        // General Knowledge (GK)
        QuestionEntity(
            categoryId = "nayab_subba",
            subject = "GK",
            questionEn = "Which is the deepest lake in Nepal?",
            questionNe = "नेपालको सबैभन्दा गहिरो ताल कुन हो?",
            optionAEn = "Rara Lake", optionBEn = "Phewa Lake", optionCEn = "Shey Phoksundo Lake", optionDEn = "Tilicho Lake",
            optionANe = "रारा ताल", optionBNe = "फेवा ताल", optionCNe = "शे–फोक्सुण्डो ताल", optionDNe = "तिलिचो ताल",
            correctIndex = 2,
            explanationEn = "Shey Phoksundo Lake in Dolpa district is the deepest lake in Nepal (~145 meters deep). Rara is the largest.",
            explanationNe = "डोल्पा जिल्लामा अवस्थित शे–फोक्सुण्डो ताल नेपालको सबैभन्दा गहिरो ताल हो (गहिराइ १४५ मिटर)।",
            year = "2080",
            examTag = "Nayab Subba"
        ),
        QuestionEntity(
            categoryId = "kharidar",
            subject = "GK",
            questionEn = "What is the total area of Nepal according to the updated official map (2077 BS)?",
            questionNe = "नेपालको अद्यावधिक नक्सा (२०७७) अनुसार नेपालको कुल क्षेत्रफल कति हो?",
            optionAEn = "147,181 sq. km", optionBEn = "147,516 sq. km", optionCEn = "148,116 sq. km", optionDEn = "146,516 sq. km",
            optionANe = "१,४७,१८१ वर्ग कि.मि.", optionBNe = "१,४७,५१६ वर्ग कि.मि.", optionCNe = "१,४८,११६ वर्ग कि.मि.", optionDNe = "१,४६,५१६ वर्ग कि.मि.",
            correctIndex = 1,
            explanationEn = "After incorporating Limpiyadhura, Lipulekh, and Kalapani in 2077 BS, Nepal's official area is 147,516 sq. km.",
            explanationNe = "लिम्पियाधुरा, लिपुलेक र कालापानी समावेश गरेपछि नेपालको कुल क्षेत्रफल १,४७,५१६ वर्ग कि.मि. कायम भएको छ।",
            year = "2081",
            examTag = "Kharidar"
        ),
        QuestionEntity(
            categoryId = "shakha_adhikrit",
            subject = "GK",
            questionEn = "Which is the longest river of Nepal?",
            questionNe = "नेपालको सबैभन्दा लामो नदी कुन हो?",
            optionAEn = "Saptakoshi", optionBEn = "Saptagandaki", optionCEn = "Karnali", optionDEn = "Mahakali",
            optionANe = "सप्तकोशी", optionBNe = "सप्तगण्डकी", optionCNe = "कर्णाली", optionDNe = "महाकाली",
            correctIndex = 2,
            explanationEn = "The Karnali River is the longest river in Nepal at approximately 507 km within Nepal's territory.",
            explanationNe = "कर्णाली नदी नेपालको सबैभन्दा लामो नदी हो (नेपालभित्रको लम्बाइ करिब ५०७ कि.मि.)।",
            year = "2078",
            examTag = "Shakha Adhikrit"
        ),
        QuestionEntity(
            categoryId = "nayab_subba",
            subject = "GK",
            questionEn = "Who is known as the 'Light of Asia' and was born in Lumbini, Nepal?",
            questionNe = "'एसियाको तारा' भनेर कसलाई चिनिन्छ?",
            optionAEn = "King Janak", optionBEn = "Gautam Buddha", optionCEn = "Araniko", optionDEn = "Brikuti",
            optionANe = "राजा जनक", optionBNe = "गौतम बुद्ध", optionCNe = "अरनिको", optionDNe = "भृकुटी",
            correctIndex = 1,
            explanationEn = "Siddhartha Gautam (Gautam Buddha) was born in Lumbini, Rupandehi district, Nepal in 623 BC.",
            explanationNe = "सिद्धार्थ गौतम (गौतम बुद्ध) को जन्म नेपालको लुम्बिनीमा इसापूर्व ६२३ मा भएको थियो।",
            year = "2079",
            examTag = "Kharidar"
        ),
        QuestionEntity(
            categoryId = "pradesh_loksewa",
            subject = "GK",
            questionEn = "How many districts does Nepal have after federalism?",
            questionNe = "संघीय संरचना पश्चात् नेपालमा कतिवटा जिल्ला रहेका छन्?",
            optionAEn = "75", optionBEn = "76", optionCEn = "77", optionDEn = "78",
            optionANe = "७५", optionBNe = "७६", optionCNe = "७७", optionDNe = "७८",
            correctIndex = 2,
            explanationEn = "Nepal has 77 districts across 7 provinces (Rukum and Nawalparasi were each split into two districts).",
            explanationNe = "नेपालमा ७ प्रदेश र ७७ जिल्ला रहेका छन् (रुकुम र नवलपरासीलाई विभाजन गरी दुई-दुई जिल्ला बनाइएको)।",
            year = "2080",
            examTag = "Pradesh Loksewa"
        ),
        QuestionEntity(
            categoryId = "other_govt",
            subject = "GK",
            questionEn = "In which district is the highest peak of the world, Sagarmatha (Mt. Everest), located?",
            questionNe = "विश्वको सर्वोच्च शिखर सगरमाथा नेपालको कुन जिल्लामा पर्दछ?",
            optionAEn = "Sankhuwasabha", optionBEn = "Solukhumbu", optionCEn = "Dolakha", optionDEn = "Taplejung",
            optionANe = "संखुवासभा", optionBNe = "सोलुखुम्बु", optionCNe = "दोलखा", optionDNe = "ताप्लेजुङ",
            correctIndex = 1,
            explanationEn = "Mt. Everest (8,848.86 m) is located in Khumbu Pasang Lhamu Rural Municipality of Solukhumbu district.",
            explanationNe = "सगरमाथा (८,८४८.८६ मि.) सोलुखुम्बु जिल्लाको खुम्बु पासाङ ल्हामु गाउँपालिकामा अवस्थित छ।",
            year = "2081",
            examTag = "Other Govt"
        ),

        // IQ & Logical Reasoning
        QuestionEntity(
            categoryId = "nayab_subba",
            subject = "IQ",
            questionEn = "Find the next number in the series: 2, 6, 12, 20, 30, ?",
            questionNe = "क्रम पूरा गर्नुहोस्: २, ६, १२, २०, ३०, ?",
            optionAEn = "36", optionBEn = "40", optionCEn = "42", optionDEn = "44",
            optionANe = "३६", optionBNe = "४०", optionCNe = "४२", optionDNe = "४४",
            correctIndex = 2,
            explanationEn = "The differences increase by 2 each time: +4, +6, +8, +10, +12. Therefore 30 + 12 = 42.",
            explanationNe = "अन्तर २ ले बढ्दै गएको छ: +४, +६, +८, +१०, +१२। त्यसैले ३० + १२ = ४२ हुन्छ।",
            year = "2080",
            examTag = "Nayab Subba IQ"
        ),
        QuestionEntity(
            categoryId = "shakha_adhikrit",
            subject = "IQ",
            questionEn = "If 'NEPAL' is coded as 'OEQBM', how is 'EXAM' coded in the same pattern?",
            questionNe = "कुनै कोड भाषामा 'NEPAL' लाई 'OEQBM' लेखिन्छ भने 'EXAM' लाई कसरी लेखिन्छ?",
            optionAEn = "FYBN", optionBEn = "FYAN", optionCEn = "DYZL", optionDEn = "FZBN",
            optionANe = "FYBN", optionBNe = "FYAN", optionCNe = "DYZL", optionDNe = "FZBN",
            correctIndex = 0,
            explanationEn = "Each letter shifts forward by +1 in the English alphabet: E→F, X→Y, A→B, M→N.",
            explanationNe = "हरेक अक्षरलाई +१ अगाडि सारिएको छ: E→F, X→Y, A→B, M→N।",
            year = "2079",
            examTag = "Shakha Adhikrit IQ"
        ),
        QuestionEntity(
            categoryId = "kharidar",
            subject = "IQ",
            questionEn = "A clock shows 3:00. What is the angle between the hour and minute hands?",
            questionNe = "घडीमा ठीक ३:०० बजेको छ भने घण्टा र मिनेट सुईबीच कति डिग्रीको कोण बन्छ?",
            optionAEn = "60°", optionBEn = "75°", optionCEn = "90°", optionDEn = "120°",
            optionANe = "६०°", optionBNe = "७५°", optionCNe = "९०°", optionDNe = "१२०°",
            correctIndex = 2,
            explanationEn = "Formula: |30H - 5.5M| = |30(3) - 0| = 90 degrees.",
            explanationNe = "सूत्र: |30H - 5.5M| = |30×3 - 0| = ९० डिग्री।",
            year = "2081",
            examTag = "Kharidar IQ"
        ),
        QuestionEntity(
            categoryId = "nayab_subba",
            subject = "IQ",
            questionEn = "Find the odd one out: Dollar, Rupee, Euro, Kilogram",
            questionNe = "समूहमा नमिल्ने पत्ता लगाउनुहोस्: डलर, रुपैयाँ, युरो, किलोग्राम",
            optionAEn = "Dollar", optionBEn = "Rupee", optionCEn = "Euro", optionDEn = "Kilogram",
            optionANe = "डलर", optionBNe = "रुपैयाँ", optionCNe = "युरो", optionDNe = "किलोग्राम",
            correctIndex = 3,
            explanationEn = "Dollar, Rupee, and Euro are currencies, whereas Kilogram is a unit of mass.",
            explanationNe = "डलर, रुपैयाँ र युरो मुद्रा हुन् भने किलोग्राम तौलको इकाई हो।",
            year = "2080",
            examTag = "IQ Test"
        ),

        // Computer Knowledge
        QuestionEntity(
            categoryId = "computer_operator",
            subject = "Computer",
            questionEn = "Which shortcut key is used to save a document with a new name (Save As) in MS Word?",
            questionNe = "MS Word मा 'Save As' गर्न कुन shortcut key प्रयोग गरिन्छ?",
            optionAEn = "Ctrl + S", optionBEn = "F12", optionCEn = "Ctrl + Shift + N", optionDEn = "Alt + F4",
            optionANe = "Ctrl + S", optionBNe = "F12", optionCNe = "Ctrl + Shift + N", optionDNe = "Alt + F4",
            correctIndex = 1,
            explanationEn = "Pressing F12 directly opens the Save As dialog box in Microsoft Word.",
            explanationNe = "MS Word मा F12 दबाउँदा सीधा 'Save As' बक्स खुल्दछ।",
            year = "2081",
            examTag = "Computer Operator"
        ),
        QuestionEntity(
            categoryId = "computer_operator",
            subject = "Computer",
            questionEn = "Which of the following is volatile memory?",
            questionNe = "तलका मध्ये कुन चाहिँ Volatile Memory हो?",
            optionAEn = "ROM", optionBEn = "SSD", optionCEn = "RAM", optionDEn = "Hard Disk",
            optionANe = "ROM", optionBNe = "SSD", optionCNe = "RAM", optionDNe = "Hard Disk",
            correctIndex = 2,
            explanationEn = "RAM (Random Access Memory) loses its data when power is turned off, making it volatile.",
            explanationNe = "विद्युत आपूर्ति बन्द भएपछि RAM मा रहेको डेटा मेटिन्छ, त्यसैले यो Volatile Memory हो।",
            year = "2080",
            examTag = "Computer Operator"
        ),
        QuestionEntity(
            categoryId = "computer_operator",
            subject = "Computer",
            questionEn = "What is the standard port number for HTTPS?",
            questionNe = "HTTPS को मानक (standard) पोर्ट नम्बर कति हो?",
            optionAEn = "21", optionBEn = "80", optionCEn = "110", optionDEn = "443",
            optionANe = "२१", optionBNe = "८०", optionCNe = "११०", optionDNe = "४४३",
            correctIndex = 3,
            explanationEn = "HTTPS uses port 443 for encrypted TLS/SSL web traffic, while HTTP uses port 80.",
            explanationNe = "सुरक्षित वेब ट्राफिकका लागि HTTPS ले पोर्ट ४४३ प्रयोग गर्दछ (HTTP ले ८०)।",
            year = "2079",
            examTag = "Computer Operator"
        ),
        QuestionEntity(
            categoryId = "computer_operator",
            subject = "Computer",
            questionEn = "In MS Excel, every formula must begin with which symbol?",
            questionNe = "MS Excel मा प्रत्येक सूत्र (Formula) कुन चिन्हबाट सुरु हुनुपर्छ?",
            optionAEn = "+", optionBEn = "=", optionCEn = "#", optionDEn = "@",
            optionANe = "+", optionBNe = "=", optionCNe = "#", optionDNe = "@",
            correctIndex = 1,
            explanationEn = "All formulas and functions in Excel start with the equals sign (=).",
            explanationNe = "Excel मा सबै Formula हरू बराबर (=) चिन्हबाट सुरु हुन्छन्।",
            year = "2080",
            examTag = "Computer Operator"
        ),

        // Nepal Rastra Bank / Banking & Economics
        QuestionEntity(
            categoryId = "nrb",
            subject = "Banking",
            questionEn = "In which year was Nepal Rastra Bank (the central bank of Nepal) established?",
            questionNe = "नेपाल राष्ट्र बैंकको स्थापना कहिले भएको हो?",
            optionAEn = "2010 BS", optionBEn = "2013 BS", optionCEn = "2015 BS", optionDEn = "2020 BS",
            optionANe = "वि.सं. २०१०", optionBNe = "वि.सं. २०१३", optionCNe = "वि.सं. २०१५", optionDNe = "वि.सं. २०२०",
            correctIndex = 1,
            explanationEn = "Nepal Rastra Bank was established on 14 Baisakh 2013 BS under the NRB Act 2012.",
            explanationNe = "नेपाल राष्ट्र बैंकको स्थापना वि.सं. २०१३ वैशाख १४ गते भएको हो।",
            year = "2081",
            examTag = "NRB Assistant"
        ),
        QuestionEntity(
            categoryId = "nrb",
            subject = "Banking",
            questionEn = "What is the main objective of Monetary Policy formulated by NRB?",
            questionNe = "नेपाल राष्ट्र बैंकले जारी गर्ने मौद्रिक नीतिको मुख्य उद्देश्य के हो?",
            optionAEn = "Collecting income tax", optionBEn = "Maintaining price & external sector stability", optionCEn = "Building national highways", optionDEn = "Conducting local elections",
            optionANe = "आयकर संकलन गर्ने", optionBNe = "मूल्य स्थिरता र बाह्य क्षेत्र सन्तुलन कायम राख्ने", optionCNe = "राजमार्ग निर्माण गर्ने", optionDNe = "स्थानीय निर्वाचन गराउने",
            correctIndex = 1,
            explanationEn = "NRB's primary mandate includes price stability, balance of payments stability, and financial sector soundness.",
            explanationNe = "मूल्य स्थिरता, शोधनान्तर स्थिरता तथा वित्तीय क्षेत्रको स्थायित्व कायम राख्नु मौद्रिक नीतिको मुख्य लक्ष्य हो।",
            year = "2080",
            examTag = "NRB Officer"
        ),
        QuestionEntity(
            categoryId = "nrb",
            subject = "Banking",
            questionEn = "What does CRR stand for in central banking?",
            questionNe = "बैंकिङ क्षेत्रमा CRR को पूरा रूप के हो?",
            optionAEn = "Credit Risk Rate", optionBEn = "Cash Reserve Ratio", optionCEn = "Central Revenue Return", optionDEn = "Capital Reserve Rate",
            optionANe = "Credit Risk Rate", optionBNe = "Cash Reserve Ratio", optionCNe = "Central Revenue Return", optionDNe = "Capital Reserve Rate",
            correctIndex = 1,
            explanationEn = "Cash Reserve Ratio (नगद मौज्दात अनुपात) is the minimum percentage of deposits banks must hold with NRB.",
            explanationNe = "Cash Reserve Ratio (नगद मौज्दात अनुपात) भन्नाले बैंकहरूले केन्द्रीय बैंकमा राख्नुपर्ने अनिवार्य नगद अनुपात हो।",
            year = "2079",
            examTag = "NRB Assistant"
        ),

        // Nepali Language
        QuestionEntity(
            categoryId = "kharidar",
            subject = "Nepali",
            questionEn = "Which of the following is the correct spelling (शुद्ध वर्णविन्यास)?",
            questionNe = "तलका मध्ये शुद्ध वर्णविन्यास भएको शब्द कुन हो?",
            optionAEn = "सार्बजनिक", optionBEn = "सार्वजनिक", optionCEn = "सारवजनिक", optionDEn = "सार्वजनीक",
            optionANe = "सार्बजनिक", optionBNe = "सार्वजनिक", optionCNe = "सारवजनिक", optionDNe = "सार्वजनीक",
            correctIndex = 1,
            explanationEn = "'सार्वजनिक' (meaning public) is the grammatically correct Nepali spelling.",
            explanationNe = "'सार्वजनिक' शब्द व्याकरण अनुसार शुद्ध वर्णविन्यास हो।",
            year = "2080",
            examTag = "Nepali Grammar"
        ),
        QuestionEntity(
            categoryId = "nayab_subba",
            subject = "Nepali",
            questionEn = "What is the synonym (पर्यायवाची शब्द) of 'आकाश'?",
            questionNe = "'आकाश' शब्दको पर्यायवाची शब्द कुन हो?",
            optionAEn = "गगन", optionBEn = "धर्ती", optionCEn = "जल", optionDEn = "पवन",
            optionANe = "गगन", optionBNe = "धर्ती", optionCNe = "जल", optionDNe = "पवन",
            correctIndex = 0,
            explanationEn = "गगन, नभ, व्योम, अम्बर are synonyms for आकाश (sky).",
            explanationNe = "गगन, नभ, व्योम, अम्बर आदि 'आकाश' का पर्यायवाची शब्द हुन्।",
            year = "2079",
            examTag = "Nepali Grammar"
        ),

        // English Language
        QuestionEntity(
            categoryId = "nayab_subba",
            subject = "English",
            questionEn = "Choose the correct preposition: He is proficient ___ English.",
            questionNe = "सही Preposition छान्नुहोस्: He is proficient ___ English.",
            optionAEn = "at", optionBEn = "in", optionCEn = "with", optionDEn = "on",
            optionANe = "at", optionBNe = "in", optionCNe = "with", optionDNe = "on",
            correctIndex = 1,
            explanationEn = "The adjective 'proficient' is followed by the preposition 'in'.",
            explanationNe = "'proficient' शब्दसँग 'in' preposition प्रयोग हुन्छ।",
            year = "2080",
            examTag = "English Grammar"
        ),
        QuestionEntity(
            categoryId = "shakha_adhikrit",
            subject = "English",
            questionEn = "Select the synonym of 'PRAGMATIC':",
            questionNe = "'PRAGMATIC' को समानार्थी शब्द छान्नुहोस्:",
            optionAEn = "Idealistic", optionBEn = "Practical", optionCEn = "Careless", optionDEn = "Rigid",
            optionANe = "Idealistic", optionBNe = "Practical", optionCNe = "Careless", optionDNe = "Rigid",
            correctIndex = 1,
            explanationEn = "Pragmatic means dealing with things sensibly and realistically (practical).",
            explanationNe = "Pragmatic को अर्थ व्यावहारिक (Practical) भन्ने हुन्छ।",
            year = "2081",
            examTag = "English Vocab"
        ),

        // Mathematics
        QuestionEntity(
            categoryId = "kharidar",
            subject = "Math",
            questionEn = "If 20% of a number is 45, what is the number?",
            questionNe = "कुनै संख्याको २०% बराबर ४५ हुन्छ भने त्यो संख्या कति होला?",
            optionAEn = "180", optionBEn = "200", optionCEn = "225", optionDEn = "250",
            optionANe = "१८०", optionBNe = "२००", optionCNe = "२२५", optionDNe = "२५०",
            correctIndex = 2,
            explanationEn = "0.20 × x = 45 → x = 45 / 0.20 = 225.",
            explanationNe = "०.२० × x = ४५ → x = ४५ ÷ ०.२० = २२५।",
            year = "2080",
            examTag = "Kharidar Math"
        ),
        QuestionEntity(
            categoryId = "nrb",
            subject = "Math",
            questionEn = "What is the simple interest on Rs. 10,000 at 8% per annum for 3 years?",
            questionNe = "रु. १०,००० को ८% वार्षिक ब्याजदरले ३ वर्षको साधारण ब्याज कति हुन्छ?",
            optionAEn = "Rs. 2,000", optionBEn = "Rs. 2,200", optionCEn = "Rs. 2,400", optionDEn = "Rs. 2,800",
            optionANe = "रु. २,०००", optionBNe = "रु. २,२००", optionCNe = "रु. २,४००", optionDNe = "रु. २,८००",
            correctIndex = 2,
            explanationEn = "SI = (P × T × R) / 100 = (10000 × 3 × 8) / 100 = Rs. 2,400.",
            explanationNe = "साधारण ब्याज (I) = (P×T×R)/100 = (10000×3×8)/100 = रु. २,४००।",
            year = "2081",
            examTag = "NRB Math"
        ),

        // Current Affairs
        QuestionEntity(
            categoryId = "shakha_adhikrit",
            subject = "Current Affairs",
            questionEn = "Which Nepali mountain peak has an updated official height of 8,848.86 meters?",
            questionNe = "सन् २०२० मा अद्यावधिक गरिएको ८,८४८.८६ मिटर उचाइ कुन हिमालको हो?",
            optionAEn = "Kanchenjunga", optionBEn = "Sagarmatha (Mt. Everest)", optionCEn = "Lhotse", optionDEn = "Makalu",
            optionANe = "कञ्चनजङ्घा", optionBNe = "सगरमाथा", optionCNe = "ल्होत्से", optionDNe = "मकालु",
            correctIndex = 1,
            explanationEn = "Nepal and China jointly announced Mt. Everest's revised height of 8,848.86 m in December 2020.",
            explanationNe = "नेपाल र चीनद्वारा संयुक्त रूपमा सगरमाथाको नयाँ उचाइ ८,८४८.८६ मिटर घोषणा गरिएको हो।",
            year = "2080",
            examTag = "Current Affairs"
        ),
        QuestionEntity(
            categoryId = "local_level",
            subject = "Current Affairs",
            questionEn = "How many total Local Levels (स्थानीय तह) currently exist in Nepal?",
            questionNe = "नेपालमा हाल जम्मा कतिवटा स्थानीय तह रहेका छन्?",
            optionAEn = "744", optionBEn = "750", optionCEn = "753", optionDEn = "760",
            optionANe = "७४४", optionBNe = "७५०", optionCNe = "७५३", optionDNe = "७६०",
            correctIndex = 2,
            explanationEn = "Nepal has 753 local levels: 6 Metropolitan Cities, 11 Sub-Metropolitan Cities, 276 Municipalities, and 460 Rural Municipalities.",
            explanationNe = "नेपालमा ६ महानगरपालिका, ११ उपमहानगरपालिका, २७६ नगरपालिका र ४६० गाउँपालिका गरी ७५३ स्थानीय तह छन्।",
            year = "2081",
            examTag = "Local Governance"
        ),
        QuestionEntity(
            categoryId = "other_govt",
            subject = "GK",
            questionEn = "Which national park in Nepal is famous for the endangered One-Horned Rhinoceros?",
            questionNe = "नेपालको कुन राष्ट्रिय निकुञ्ज एकसिङ्गे गैंडाका लागि प्रसिद्ध छ?",
            optionAEn = "Sagarmatha NP", optionBEn = "Chitwan NP", optionCEn = "Rara NP", optionDEn = "Langtang NP",
            optionANe = "सगरमाथा राष्ट्रिय निकुञ्ज", optionBNe = "चितवन राष्ट्रिय निकुञ्ज", optionCNe = "रारा राष्ट्रिय निकुञ्ज", optionDNe = "लाङटाङ राष्ट्रिय निकुञ्ज",
            correctIndex = 1,
            explanationEn = "Chitwan National Park (established 2030 BS / 1973) is Nepal's first national park and a UNESCO World Heritage Site.",
            explanationNe = "चितवन राष्ट्रिय निकुञ्ज (२०३० सालमा स्थापित) नेपालको पहिलो राष्ट्रिय निकुञ्ज हो र एकसिङ्गे गैंडाका लागि विश्व प्रसिद्ध छ।",
            year = "2080",
            examTag = "GK"
        ),
        QuestionEntity(
            categoryId = "pradesh_loksewa",
            subject = "GK",
            questionEn = "How many provinces are established by the Constitution of Nepal 2072?",
            questionNe = "नेपालको संविधान २०७२ ले नेपाललाई कतिवटा प्रदेशमा विभाजन गरेको छ?",
            optionAEn = "5", optionBEn = "6", optionCEn = "7", optionDEn = "8",
            optionANe = "५", optionBNe = "६", optionCNe = "७", optionDNe = "८",
            correctIndex = 2,
            explanationEn = "Nepal is divided into 7 provinces: Koshi, Madhesh, Bagmati, Gandaki, Lumbini, Karnali, and Sudurpashchim.",
            explanationNe = "नेपालमा कोशी, मधेश, बागमती, गण्डकी, लुम्बिनी, कर्णाली र सुदूरपश्चिम गरी ७ प्रदेश रहेका छन्।",
            year = "2079",
            examTag = "Pradesh GK"
        ),
    )

    val oldPapers = listOf(
        OldPaperEntity(
            categoryId = "nayab_subba",
            titleEn = "Nayab Subba First Paper (2080 BS)",
            titleNe = "नायब सुब्बा प्रथम पत्र (२०८०)",
            year = "2080",
            subject = "GK & IQ",
            totalQuestions = 50,
            paperContent = "Public Service Commission — Non-Gazetted First Class (Nayab Subba)\nYear: 2080 BS | Full Marks: 100 | Time: 45 Minutes | Negative Marking: 20%\n\nSection A: General Knowledge (30 Questions)\n1. When was the Constitution of Nepal promulgated? (Answer: 3 Ashoj 2072)\n2. Which is the deepest lake in Nepal? (Answer: Shey Phoksundo)\n3. What is the revised height of Mt. Everest? (Answer: 8,848.86 m)\n4. Total number of Local Levels in Nepal? (Answer: 753)\n\nSection B: General Mental Ability Test / IQ (20 Questions)\n5. Complete series: 2, 6, 12, 20, 30, ? (Answer: 42)\n6. Odd one out: Dollar, Rupee, Euro, Kilogram (Answer: Kilogram)\n\nInstructions: Each correct answer carries 2 marks. 20% (0.4 marks) deducted for each incorrect answer.",
            answerKeyText = "1-A, 2-C, 3-B, 4-C, 5-C, 6-D • Full 20% negative marking scheme applied."
        ),
        OldPaperEntity(
            categoryId = "kharidar",
            titleEn = "Kharidar First Paper (2081 BS)",
            titleNe = "खरिदार प्रथम पत्र (२०८१)",
            year = "2081",
            subject = "GK & IQ",
            totalQuestions = 50,
            paperContent = "Public Service Commission — Non-Gazetted Second Class (Kharidar)\nYear: 2081 BS | Full Marks: 100 | Time: 45 Minutes\n\n1. Updated total area of Nepal? (147,516 sq. km)\n2. Number of Fundamental Rights in Constitution? (31)\n3. Angle between clock hands at 3:00? (90°)\n4. If 20% of x is 45, find x. (225)\n5. Correct spelling: सार्वजनिक\n\nDetailed tip: Focus strongly on Geography of Nepal, Fundamental Rights, and Percentage/Ratio math problems.",
            answerKeyText = "1-B, 2-C, 3-C, 4-C, 5-B • Pass marks: 40%"
        ),
        OldPaperEntity(
            categoryId = "shakha_adhikrit",
            titleEn = "Shakha Adhikrit First Paper (2079 BS)",
            titleNe = "शाखा अधिकृत प्रथम पत्र (२०७९)",
            year = "2079",
            subject = "GK, IQ & English",
            totalQuestions = 100,
            paperContent = "Public Service Commission — Gazetted Third Class (Section Officer)\nYear: 2079 BS | Full Marks: 100 | Time: 90 Minutes\n\nPart I: General Awareness (50 Marks)\n- Constitution structure: 35 Parts, 308 Articles, 9 Schedules\n- Longest river of Nepal: Karnali\n- Seven provinces federal division\n\nPart II: Aptitude & IQ (30 Marks)\n- Coding-Decoding: NEPAL→OEQBM, EXAM→FYBN\n\nPart III: English Language (20 Marks)\n- Synonym of PRAGMATIC: Practical\n- Preposition usage: proficient in English",
            answerKeyText = "Official PSC Answer Key verified. Use Mock Test mode to simulate 90-minute pacing."
        ),
        OldPaperEntity(
            categoryId = "computer_operator",
            titleEn = "Computer Operator Objective Paper (2080 BS)",
            titleNe = "कम्प्युटर अपरेटर वस्तुगत प्रश्नपत्र (२०८०)",
            year = "2080",
            subject = "Computer",
            totalQuestions = 50,
            paperContent = "Lok Sewa Aayog — Computer Operator\nYear: 2080 BS | Full Marks: 50 | Time: 45 Minutes\n\n1. Shortcut for Save As in MS Word: F12\n2. Volatile memory example: RAM\n3. Standard HTTPS port: 443\n4. Formula starting symbol in Excel: =\n\nPractical note: First paper qualifies candidates for the typing and MS Office practical examination.",
            answerKeyText = "1-B, 2-C, 3-D, 4-B • Practical follows objective pass."
        ),
        OldPaperEntity(
            categoryId = "nrb",
            titleEn = "NRB Assistant Pre-Test (2080 BS)",
            titleNe = "नेपाल राष्ट्र बैंक सहायक पूर्व-परीक्षा (२०८०)",
            year = "2080",
            subject = "Banking & Math",
            totalQuestions = 50,
            paperContent = "Nepal Rastra Bank — Assistant (Level 4)\nYear: 2080 BS | Focus: Banking, Economics, Accounts & Math\n\n1. NRB Establishment Year: 14 Baisakh 2013 BS\n2. Monetary Policy primary objective: Price & external stability\n3. CRR Full Form: Cash Reserve Ratio\n4. Simple Interest calculation: Rs. 10,000 × 8% × 3 = Rs. 2,400",
            answerKeyText = "1-B, 2-B, 3-B, 4-C • Negative marking: 20%"
        ),
        OldPaperEntity(
            categoryId = "local_level",
            titleEn = "Local Level Administrative Paper (2081 BS)",
            titleNe = "स्थानीय तह प्रशासनिक सेवा (२०८१)",
            year = "2081",
            subject = "Constitution & GK",
            totalQuestions = 50,
            paperContent = "Province & Local Level Service Examination\nYear: 2081 BS | Focus: Local Governance Act 2074 & Schedule 8\n\n1. Exclusive powers of Local Level: Schedule 8\n2. Total Local Levels in Nepal: 753\n3. Local Government Operation Act: 2074 BS\n4. Provincial exclusive powers: Schedule 6",
            answerKeyText = "1-C, 2-C, 3-A, 4-B • Review Constitution Schedule 5–9 before exam."
        ),
    )

    val mockTests = listOf(
        MockTestEntity(
            categoryId = "nayab_subba",
            titleEn = "Nayab Subba Full Mock Test #1",
            titleNe = "नायब सुब्बा पूर्ण नमुना परीक्षा #१",
            durationMinutes = 15,
            totalQuestions = 15,
            marksPerQuestion = 2.0,
            negativeMarking = 0.4,
            passingPercentage = 40
        ),
        MockTestEntity(
            categoryId = "kharidar",
            titleEn = "Kharidar First Paper Drill",
            titleNe = "खरिदार प्रथम पत्र अभ्यास सेट",
            durationMinutes = 12,
            totalQuestions = 12,
            marksPerQuestion = 2.0,
            negativeMarking = 0.4,
            passingPercentage = 40
        ),
        MockTestEntity(
            categoryId = "shakha_adhikrit",
            titleEn = "Officer (Adhikrit) Rapid Assessment",
            titleNe = "शाखा अधिकृत द्रुत मूल्यांकन",
            durationMinutes = 20,
            totalQuestions = 18,
            marksPerQuestion = 2.0,
            negativeMarking = 0.4,
            passingPercentage = 45
        ),
        MockTestEntity(
            categoryId = "computer_operator",
            titleEn = "Computer Operator IT Mock",
            titleNe = "कम्प्युटर अपरेटर आइटी नमुना",
            durationMinutes = 10,
            totalQuestions = 10,
            marksPerQuestion = 1.0,
            negativeMarking = 0.2,
            passingPercentage = 40
        ),
        MockTestEntity(
            categoryId = "nrb",
            titleEn = "NRB Banking & Math Special",
            titleNe = "राष्ट्र बैंक बैंकिङ विशेष सेट",
            durationMinutes = 15,
            totalQuestions = 12,
            marksPerQuestion = 2.0,
            negativeMarking = 0.4,
            passingPercentage = 40
        ),
        MockTestEntity(
            categoryId = "pradesh_loksewa",
            titleEn = "All-Nepal GK & Constitution Marathon",
            titleNe = "नेपाल सामान्य ज्ञान र संविधान म्याराथन",
            durationMinutes = 15,
            totalQuestions = 14,
            marksPerQuestion = 2.0,
            negativeMarking = 0.0,
            passingPercentage = 40
        ),
    )

    val studyMaterials = listOf(
        StudyMaterialEntity(
            subject = "GK",
            titleEn = "Nepal Geography Quick Notes",
            titleNe = "नेपालको भूगोल संक्षिप्त नोट",
            summaryEn = "Borders, rivers, lakes, mountains, area & climatic zones",
            summaryNe = "सीमाना, नदी, ताल, हिमाल, क्षेत्रफल तथा हावापानी",
            contentBody = "NEPAL GEOGRAPHY — HIGH-YIELD LOKSEWA NOTES\n\n• Total Area (Updated 2077 BS): 147,516 sq. km\n• East-West Average Length: 885 km | North-South Width: 193 km\n• Coordinates: 26°22'N to 30°27'N latitude, 80°04'E to 88°12'E longitude\n• Deepest Lake: Shey Phoksundo (Dolpa, 145 m)\n• Largest Lake: Rara Lake (Mugu)\n• Highest Lake: Tilicho / Kajin Sara debate (study PSC updates)\n• Longest River: Karnali (507 km in Nepal)\n• Highest Peak: Sagarmatha (8,848.86 m, Solukhumbu)\n• Provinces: 7 | Districts: 77 | Local Levels: 753\n• Conservation: 12 National Parks, 1 Wildlife Reserve, 1 Hunting Reserve, 6 Conservation Areas.",
            readMinutes = 8
        ),
        StudyMaterialEntity(
            subject = "Constitution",
            titleEn = "Constitution of Nepal 2072 Essentials",
            titleNe = "नेपालको संविधान २०७२ महत्वपूर्ण सार",
            summaryEn = "35 Parts, 308 Articles, 9 Schedules & Fundamental Rights",
            summaryNe = "३५ भाग, ३०८ धारा, ९ अनुसूची तथा ३१ मौलिक हक",
            contentBody = "CONSTITUTION OF NEPAL (2072 BS)\n\n• Promulgation Date: 3 Ashoj 2072 BS\n• Structure: 35 Parts, 308 Articles, 9 Schedules\n• Key Schedules:\n  - Schedule 5: Federal Exclusive Powers\n  - Schedule 6: Provincial Exclusive Powers\n  - Schedule 7: Concurrent (Federal + Provincial)\n  - Schedule 8: Local Level Exclusive Powers (22 items)\n  - Schedule 9: Concurrent (All 3 levels)\n• Fundamental Rights: Part 3, Articles 16–46 (31 Rights)\n• Fundamental Duties: Article 48 (4 Duties)\n• Federal Parliament: House of Representatives (275 members) + National Assembly (59 members)\n• Constitutional Bodies: PSC (Part 23, Art 242), CIAA (Part 21), Election Commission (Part 24).",
            readMinutes = 12
        ),
        StudyMaterialEntity(
            subject = "IQ",
            titleEn = "IQ & Mental Ability Formula Sheet",
            titleNe = "आइक्यु (IQ) र तार्किक क्षमता सूत्र संग्रह",
            summaryEn = "Series, coding, clock angles, directions & ratios",
            summaryNe = "श्रेणीक्रम, कोडिङ, घडी कोण तथा दिशा ज्ञान",
            contentBody = "IQ & LOGICAL REASONING CHEAT SHEET\n\n1. Clock Angle Formula: |30H − 5.5M|\n   - Example: At 3:00 → |90 − 0| = 90°\n2. Number Series Patterns:\n   - Square/Cube gaps, prime numbers, alternating differences\n3. Letter Positions (EJOTY): E=5, J=10, O=15, T=20, Y=25\n4. Direction Sense: Draw N-S-E-W cross; apply Pythagoras (a²+b²=c²) for shortest distance.\n5. Blood Relations: Map generations vertically before reading final question.",
            readMinutes = 7
        ),
        StudyMaterialEntity(
            subject = "Computer",
            titleEn = "Computer Operator Core Handbook",
            titleNe = "कम्प्युटर अपरेटर आधारभूत पुस्तिका",
            summaryEn = "Memory types, ports, shortcuts, DBMS & networking",
            summaryNe = "मेमोरी, पोर्ट नम्बर, सर्टकट कि तथा नेटवर्किङ",
            contentBody = "COMPUTER KNOWLEDGE SUMMARY\n\n• Memory Hierarchy: Registers > Cache > RAM > SSD/HDD\n• Volatile: RAM | Non-volatile: ROM, SSD, Flash\n• Common Ports: FTP (21), SSH (22), SMTP (25), DNS (53), HTTP (80), HTTPS (443)\n• MS Word Shortcuts:\n  - Ctrl+S (Save), F12 (Save As), Ctrl+H (Replace), Ctrl+E (Center)\n• MS Excel: Every formula starts with '='; absolute cell ref uses '$'\n• OSI 7 Layers: Physical, Data Link, Network, Transport, Session, Presentation, Application.",
            readMinutes = 10
        ),
        StudyMaterialEntity(
            subject = "Nepali",
            titleEn = "Nepali Grammar & Official Writing",
            titleNe = "नेपाली व्याकरण र टिप्पणी लेखन",
            summaryEn = "Spelling rules, synonyms, antonyms & letter formats",
            summaryNe = "वर्णविन्यास, पर्यायवाची, विपरीतार्थी र चिठी ढाँचा",
            contentBody = "नेपाली भाषा तथा व्याकरण सार\n\n• शुद्ध वर्णविन्यास ध्यान दिनुपर्ने नियमहरू: 'सार्वजनिक', 'राष्ट्रिय', 'संविधान', 'अन्तर्गत', 'जिम्मेवारी'\n• पर्यायवाची शब्द:\n  - आकाश: गगन, नभ, अम्बर\n  - पानी: जल, नीर, सलिल\n  - पृथ्वी: धर्ती, वसुन्धरा, भुमि\n• टिप्पणी लेखन: संक्षिप्त, स्पष्ट, कानुनी आधार खुलेको र निष्कर्षसहितको हुनुपर्छ।\n• कार्यालय पत्रका अङ्ग: मिति, पत्र संख्या, चलानी नम्बर, विषय, सम्बोधन, मुख्य व्यहोरा, दस्तखत।",
            readMinutes = 9
        ),
        StudyMaterialEntity(
            subject = "English",
            titleEn = "English Grammar for Loksewa",
            titleNe = "लोकसेवा अंग्रेजी व्याकरण नोट",
            summaryEn = "Prepositions, idioms, vocabulary & active/passive voice",
            summaryNe = "Prepositions, Vocab तथा Voice नियमहरू",
            contentBody = "ENGLISH FOR LOKSEWA EXAMINATIONS\n\n• High-Frequency Prepositions:\n  - Proficient IN | Good AT | Interested IN | Rely ON | Abide BY | Comply WITH\n• Key Vocabulary Synonyms:\n  - Pragmatic = Practical | Diligent = Hardworking | Candid = Honest | Ambiguous = Unclear\n• Subject-Verb Agreement:\n  - 'Either...or' & 'Neither...nor' agree with the nearest subject.\n  - Collective nouns take singular verbs when acting as one unit.",
            readMinutes = 8
        ),
        StudyMaterialEntity(
            subject = "Math",
            titleEn = "Quantitative Aptitude Quick Formulas",
            titleNe = "गणित महत्वपूर्ण सूत्र संग्रह",
            summaryEn = "Percentage, profit-loss, SI/CI & work-time",
            summaryNe = "प्रतिशत, नाफा-नोक्सान, ब्याज तथा काम-समय",
            contentBody = "MATHEMATICS FORMULAS\n\n• Simple Interest: SI = (P × T × R) / 100\n• Compound Amount: CA = P(1 + R/100)^T\n• Profit % = (Profit / CP) × 100 | Loss % = (Loss / CP) × 100\n• Average = Sum of observations / Count\n• Work & Time: Combined rate = 1/A + 1/B\n• Speed = Distance / Time (1 m/s = 3.6 km/h).",
            readMinutes = 6
        ),
        StudyMaterialEntity(
            subject = "Current Affairs",
            titleEn = "Nepal Current Affairs & Federalism",
            titleNe = "नेपाल समसामयिक र संघीयता नोट",
            summaryEn = "Updated statistics, federalism facts & national milestones",
            summaryNe = "नयाँ तथ्यांक, प्रदेश संरचना तथा महत्वपूर्ण घटनाक्रम",
            contentBody = "CURRENT AFFAIRS & GOVERNANCE SNAPSHOT\n\n• 7 Provinces: Koshi, Madhesh, Bagmati, Gandaki, Lumbini, Karnali, Sudurpashchim\n• Local Levels: 6 Metro + 11 Sub-Metro + 276 Municipalities + 460 Rural Municipalities = 753\n• Central Bank: Nepal Rastra Bank (Est. 2013 BS)\n• Mt. Everest Revised Height: 8,848.86 meters (announced Dec 2020)\n• Digital Nepal Framework emphasizes e-Governance, health, education & agriculture digitization.",
            readMinutes = 7
        ),
        StudyMaterialEntity(
            subject = "Banking",
            titleEn = "NRB & Banking Concepts Digest",
            titleNe = "नेपाल राष्ट्र बैंक र बैंकिङ नोट",
            summaryEn = "CRR, SLR, Repo rate, Monetary Policy & BAFIA",
            summaryNe = "CRR, SLR, मौद्रिक नीति तथा बाफिया ऐन",
            contentBody = "BANKING & MONETARY POLICY BASICS\n\n• NRB Established: 14 Baisakh 2013 BS (NRB Act 2058 governs current operations)\n• CRR (Cash Reserve Ratio): Minimum cash balance BFIs maintain with NRB\n• SLR (Statutory Liquidity Ratio): Reserves held in cash/gold/govt securities\n• Bank Classes in Nepal: Class A (Commercial), B (Development), C (Finance), D (Microfinance)\n• Primary Monetary Policy Goals: Price stability, external sector balance, sustainable growth.",
            readMinutes = 11
        ),
    )

    val notices = listOf(
        NoticeEntity(
            titleEn = "Nayab Subba 2082 Preparation Mock Live",
            titleNe = "नायब सुब्बा २०८२ नमुना परीक्षा सुरु",
            bodyEn = "Attempt the newly updated 15-question rapid mock test with 20% negative marking to sharpen speed and accuracy.",
            bodyNe = "२०% नेगेटिभ मार्किङ सहितको नयाँ नायब सुब्बा नमुना परीक्षा आजै अभ्यास गर्नुहोस्।",
            category = "MOCK",
            publishedDate = "2082-09-12"
        ),
        NoticeEntity(
            titleEn = "New Constitution & Local Level MCQs Added",
            titleNe = "नयाँ संविधान र स्थानीय तह प्रश्नहरू थपियो",
            bodyEn = "Fresh bilingual MCQs covering Schedules 5–9, Fundamental Rights, and Local Government Act are now available in Practice.",
            bodyNe = "अनुसूची ५–९, मौलिक हक र स्थानीय सरकार सञ्चालन सम्बन्धी नयाँ प्रश्नहरू थपिएका छन्।",
            category = "QUESTION",
            publishedDate = "2082-09-10"
        ),
        NoticeEntity(
            titleEn = "Updated Study Notes: Nepal Geography & NRB",
            titleNe = "अद्यावधिक नोट: नेपाल भूगोल र राष्ट्र बैंक",
            bodyEn = "Concise revision PDFs/notes for Geography of Nepal and Banking concepts are now ready for offline download.",
            bodyNe = "नेपालको भूगोल र बैंकिङ सम्बन्धी संक्षिप्त नोटहरू अब अफलाइन पढ्न र सेभ गर्न सकिन्छ।",
            category = "MATERIAL",
            publishedDate = "2082-09-08"
        ),
        NoticeEntity(
            titleEn = "Exam Reminder: Daily 15-Minute MCQ Streak",
            titleNe = "अभ्यास सूचना: दैनिक १५ मिनेट MCQ अभ्यास",
            bodyEn = "Consistent daily practice improves retention by over 60%. Complete your Daily Quiz from the Home dashboard today.",
            bodyNe = "नियमित दैनिक अभ्यासले सफलताको सम्भावना बढाउँछ। आजको दैनिक क्विज पूरा गर्नुहोस्।",
            category = "EXAM",
            publishedDate = "2082-09-05"
        ),
        NoticeEntity(
            titleEn = "Local Mode Active (Offline Ready)",
            titleNe = "अफलाइन मोड सक्रिय",
            bodyEn = "All questions, notes, mock tests, and progress analytics are stored securely on your device.",
            bodyNe = "सबै प्रश्न, नोट र नतिजाहरू तपाईंको डिभाइसमा सुरक्षित रूपमा भण्डारण गरिएका छन्।",
            category = "GENERAL",
            publishedDate = "2082-09-01"
        ),
    )
}
