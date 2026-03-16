class MXPlayerSongs {
    public static void main(String[] args) {

        String OTT = "MXPlayer Songs";

        // Kannada Songs
        String KannadaSongs[] = {
            "Jothe Jotheyali", "Neene Bari Neene", "Anisuthide", "Karagida Baaninalli",
            "Yenammi Yenammi", "Minchagi Neenu", "Mussanje Veleli", "Male Ninge Bare",
            "Samajavaragamana", "Neeli Neeli Aakasam",
            "Thaarame Thaarame", "Huttidare Kannada", "Belageddu", "Aalapane",
            "Yaare Nee Devatheya", "Hudugaru", "Nooru Janmaku", "Maleyali Jotheyali",
            "Mungaru Male", "Neene Neene", "Anisuthide Remix", "Kannadada Kotyadhipathi",
            "Gaalipata Song", "Munjaane Maleya", "Jagave Neenu", "Ninna Snehadinda",
            "Kariya I Love You", "Chanda Chanda", "Karagida Baaninalli Remix", "Madhuram Madhuram"
        };

        // Hindi Songs
        String HindiSongs[] = {
            "Tum Hi Ho", "Channa Mereya", "Tera Ban Jaunga", "Kabira",
            "Raabta", "Pal", "Sun Saathiya", "Bolna",
            "Dil Diyan Gallan", "Hawayein", "Ae Dil Hai Mushkil", "Bekhayali",
            "Jeene Laga Hoon", "Soch Na Sake", "Kaun Tujhe", "Janam Janam",
            "Tujhe Kitna Chahne Lage", "Shayad", "Phir Bhi Tumko Chahunga", "Kesariya",
            "Raatan Lambiyan", "Mast Magan", "Zaalima", "Dilbara",
            "Pachtaoge", "Tera Yaar Hoon Main", "Ghungroo", "Deewani Mastani", "Kalank Title Track", "Manike"
        };

        // Tamil Songs
        String TamilSongs[] = {
            "Rowdy Baby", "Vaathi Coming", "Butta Bomma", "Marana Mass",
            "Anbil Avan", "Aalaporan Tamizhan", "Enna Solla Pogirai", "Kutty Story",
            "Naan Pizhaippeno", "Vinnaithaandi Varuvaayaa", "Thaarame Thaarame", "Kanave Kanave",
            "Veyyon Silli", "Soorarai Pottru Title Track", "Verithanam", "Singappenney",
            "Chellamma", "Pudhu Metro Rail", "Ponni Nadhi", "Veyilodu Vilayadi",
            "Aagayam Thee", "Sanda Kozhi", "Yaar Indha Saalai Oram", "Madura Veeran",
            "Nenjukulle", "Nenjukkul Peidhidum", "Vaadi Pulla Vaadi", "Adiye", "Rowdy Baby Remix"
        };

        // Telugu Songs
        String TeluguSongs[] = {
            "Butta Bomma", "Ramuloo Ramulaa", "Samajavaragamana", "Mind Block",
            "Dheera Dheera", "Inkem Inkem Inkem Kaavaale", "Priyathama", "Jala Jala Jalapaatham Nuvvu",
            "Yentha Sakkagunnave", "Seeti Maar", "Suryudivo Chandrudivo", "Nee Kallalona",
            "Vachinde", "Kusu Kusu", "Kanipinchina", "Vachche Lagna", "Humsafar", "Bharat Ane Nenu Title Track",
            "Nuvvu Naatho Emannavo", "Aamani Unte", "Cinema Cinemalu", "Oosupodu", "Pilla Raa", "Dosti",
            "Ranga Ranga", "Telusa Telusa", "Priyuralo Paddhaku", "Evare", "Sita Ramam", "Butta Bomma Remix"
        };

        // Malayalam Songs
        String MalayalamSongs[] = {
            "Jimikki Kammal", "Entammede Jimikki Kammal", "Madhurame", "Malare",
            "Uyire Uyire", "Pathiye", "Pavizha Mazhaye", "Nilaavil",
            "Raavu Maayave", "Manikya Malaraya Poovi", "Oru Adaar Love Song", "Vaanam Kottattum",
            "Aaro Nenjil", "Kudukku", "Parayuvaan", "Neeyen", "Thumbi Penne", "Kanninima",
            "Uyiril Thodum", "Mizhiyoram", "Raakkuyil", "Munbe Vaa", "Vellitheril", "Nenjodu Cherthu",
            "Poovithalai", "Onnum Mindaathe", "Pavizha", "Chundari Penne", "Oru Thaaram", "Jimikki Kammal Remix"
        };

        // Print OTT Platform
        System.out.println("The OTT Platform: " + OTT);

        // Kannada Songs
        System.out.println("\nKannada Songs:\n"
            + KannadaSongs[0] + "\n" + KannadaSongs[1] + "\n" + KannadaSongs[2] + "\n"
            + KannadaSongs[3] + "\n" + KannadaSongs[4] + "\n" + KannadaSongs[5] + "\n"
            + KannadaSongs[6] + "\n" + KannadaSongs[7] + "\n" + KannadaSongs[8] + "\n"
            + KannadaSongs[9] + "\n" + KannadaSongs[10] + "\n" + KannadaSongs[11] + "\n"
            + KannadaSongs[12] + "\n" + KannadaSongs[13] + "\n" + KannadaSongs[14] + "\n"
            + KannadaSongs[15] + "\n" + KannadaSongs[16] + "\n" + KannadaSongs[17] + "\n"
            + KannadaSongs[18] + "\n" + KannadaSongs[19] + "\n" + KannadaSongs[20] + "\n"
            + KannadaSongs[21] + "\n" + KannadaSongs[22] + "\n" + KannadaSongs[23] + "\n"
            + KannadaSongs[24] + "\n" + KannadaSongs[25] + "\n" + KannadaSongs[26] + "\n"
            + KannadaSongs[27] + "\n" + KannadaSongs[28] + "\n" + KannadaSongs[29]
        );

        // Hindi Songs - concatenation
        System.out.println("\nHindi Songs:\n"
            + HindiSongs[0] + "\n" + HindiSongs[1] + "\n" + HindiSongs[2] + "\n"
            + HindiSongs[3] + "\n" + HindiSongs[4] + "\n" + HindiSongs[5] + "\n"
            + HindiSongs[6] + "\n" + HindiSongs[7] + "\n" + HindiSongs[8] + "\n"
            + HindiSongs[9] + "\n" + HindiSongs[10] + "\n" + HindiSongs[11] + "\n"
            + HindiSongs[12] + "\n" + HindiSongs[13] + "\n" + HindiSongs[14] + "\n"
            + HindiSongs[15] + "\n" + HindiSongs[16] + "\n" + HindiSongs[17] + "\n"
            + HindiSongs[18] + "\n" + HindiSongs[19] + "\n" + HindiSongs[20] + "\n"
            + HindiSongs[21] + "\n" + HindiSongs[22] + "\n" + HindiSongs[23] + "\n"
            + HindiSongs[24] + "\n" + HindiSongs[25] + "\n" + HindiSongs[26] + "\n"
            + HindiSongs[27] + "\n" + HindiSongs[28] + "\n" + HindiSongs[29]
        );

        // Tamil Songs - concatenation
        System.out.println("\nTamil Songs:\n"
            + TamilSongs[0] + "\n" + TamilSongs[1] + "\n" + TamilSongs[2] + "\n"
            + TamilSongs[3] + "\n" + TamilSongs[4] + "\n" + TamilSongs[5] + "\n"
            + TamilSongs[6] + "\n" + TamilSongs[7] + "\n" + TamilSongs[8] + "\n"
            + TamilSongs[9] + "\n" + TamilSongs[10] + "\n" + TamilSongs[11] + "\n"
            + TamilSongs[12] + "\n" + TamilSongs[13] + "\n" + TamilSongs[14] + "\n"
            + TamilSongs[15] + "\n" + TamilSongs[16] + "\n" + TamilSongs[17] + "\n"
            + TamilSongs[18] + "\n" + TamilSongs[19] + "\n" + TamilSongs[20] + "\n"
            + TamilSongs[21] + "\n" + TamilSongs[22] + "\n" + TamilSongs[23] + "\n"
            + TamilSongs[24] + "\n" + TamilSongs[25] + "\n" + TamilSongs[26] + "\n"
            + TamilSongs[27] + "\n" + TamilSongs[28]
        );

        // Telugu Songs - concatenation
        System.out.println("\nTelugu Songs:\n"
            + TeluguSongs[0] + "\n" + TeluguSongs[1] + "\n" + TeluguSongs[2] + "\n"
            + TeluguSongs[3] + "\n" + TeluguSongs[4] + "\n" + TeluguSongs[5] + "\n"
            + TeluguSongs[6] + "\n" + TeluguSongs[7] + "\n" + TeluguSongs[8] + "\n"
            + TeluguSongs[9] + "\n" + TeluguSongs[10] + "\n" + TeluguSongs[11] + "\n"
            + TeluguSongs[12] + "\n" + TeluguSongs[13] + "\n" + TeluguSongs[14] + "\n"
            + TeluguSongs[15] + "\n" + TeluguSongs[16] + "\n" + TeluguSongs[17] + "\n"
            + TeluguSongs[18] + "\n" + TeluguSongs[19] + "\n" + TeluguSongs[20] + "\n"
            + TeluguSongs[21] + "\n" + TeluguSongs[22] + "\n" + TeluguSongs[23] + "\n"
            + TeluguSongs[24] + "\n" + TeluguSongs[25] + "\n" + TeluguSongs[26] + "\n"
            + TeluguSongs[27] + "\n" + TeluguSongs[28] + "\n" + TeluguSongs[29]
        );

        // Malayalam Songs - concatenation
        System.out.println("\nMalayalam Songs:\n"
            + MalayalamSongs[0] + "\n" + MalayalamSongs[1] + "\n" + MalayalamSongs[2] + "\n"
            + MalayalamSongs[3] + "\n" + MalayalamSongs[4] + "\n" + MalayalamSongs[5] + "\n"
            + MalayalamSongs[6] + "\n" + MalayalamSongs[7] + "\n" + MalayalamSongs[8] + "\n"
            + MalayalamSongs[9] + "\n" + MalayalamSongs[10] + "\n" + MalayalamSongs[11] + "\n"
            + MalayalamSongs[12] + "\n" + MalayalamSongs[13] + "\n" + MalayalamSongs[14] + "\n"
            + MalayalamSongs[15] + "\n" + MalayalamSongs[16] + "\n" + MalayalamSongs[17] + "\n"
            + MalayalamSongs[18] + "\n" + MalayalamSongs[19] + "\n" + MalayalamSongs[20] + "\n"
            + MalayalamSongs[21] + "\n" + MalayalamSongs[22] + "\n" + MalayalamSongs[23] + "\n"
            + MalayalamSongs[24] + "\n" + MalayalamSongs[25] + "\n" + MalayalamSongs[26] + "\n"
            + MalayalamSongs[27] + "\n" + MalayalamSongs[28] + "\n" + MalayalamSongs[29]
        );
    }
}
