package core.utils;

import java.time.LocalDate;
import java.util.Random;

public class RandomUtils {
    // define few firstNames and lastNames
    private static String[] maleFirstNames = {"Andy","Aaron","Andrew","Arthur","Anthony","Adrian","Albert","Adam","Alexander","Alan","Austin","Apollo",
            "Bryce","Brian","Bruno","Bruce","Benjamin","Barron","Billy","Bernard","Barney","Cedric","Chris","Christopher","Carter","Charlie","Charles","Cristian","Calan",
            "David","Daniel","Damian","Dylan","Dennis","Dean","Dominic","Diego","Derek","Drake","Devon","Erik","Ethan","Edward","Elliott","Edwin","Eddie","Edbert",
            "Ferd","Finnegan","Frank","Francis","Frederick","Franco","Floyd","Fulton","Fernando","Gabriel","George","Gary","Gavin","Gareth","Gerhard","Graham",
            "Henry","Harry","Hayden","Hudson","Hector","Hendrick","Ian","Issac","Jonathan","Jeremy","Jack","John","James","Jimmy","Jacob","Justin","Joseph","Jeffrey","Joshua","Jayden",
            "Kevin","Kendrick","Kinsley","Kenny","Kayleb","Kasey","Louis","Leo","Liam","Luke","Lucas","Logan","Leonardo","Levin","Landon","Larry","Leon","Loukas",
            "Mark","Max","Martin","Mateo","Maddox","Matthew","Michael","Mike","Maxwell","Malcolm","Marcus","Markelle","Maurice","Nick","Noah","Nicholas","Neil","Nathan","Nigel","Neville",
            "Oliver","Orlando","Oscar","Osman","Otto","Orion","Peter","Philip","Pablo","Paul","Percy","Patrick","Phineas","Paxton","Peyton",
            "Richard","Ricardo","Robert","Ryan","Robin","Roger","Reagan","Ron","Ronald","Rupert","Remy","Russell","Royce","Ralph","Rodolfo","Ranulpth","Rocco",
            "Steven","Samuel","Scott","Shawn","Seamus","Sean","Stephen","Sullivan","Sebastian","Theodore","Timothy","Timmy","Thomas","Tony","Troy","Tom","Trevor","Travis",
            "Vincent","Vernon","Victor","Vance","Wade","Will","Wayne","Xavier","Zayn","Zander"};

    private static String[] femaleFirstNames = {"Anna","Amy","Alice","Aurora","Amanda","Angela","Ashley","Ariel","Athena","Arianna","Amelia","Audrey","Anastasia","Amber",
            "Beverly","Bella","Britney","Betty","Bethany","Billie","Brianna","Chloe","Clara","Charlotte","Christina","Crystal","Cindy","Catherine","Caroline","Camille","Casey",
            "Daisy","Dakota","Danielle","Dorothy","Diana","Dana","Demi","Dory","Emily","Eugene","Emma","Elizabeth","Ella","Elena","Estelle","Esther","Evelyn",
            "Francesca","Fiona","Francesca","Flora","Giselle","Gabriella","Gloria","Gwyneth","Gwen","Grace","Gemma","Genevieve","Hana","Helena","Hannah","Halsey","Hilary","Harper","Helga",
            "Isabella","Irene","Ivanna","Ida","Isla","Jasmine","Julie","Julianna","Julia","Jane","Jessica","Jenna","Jennie","Joyce","Juliette","Joanna","Jennifer","Jacqueline",
            "Katie","Katherine","Karen","Karina","Kelly","Kimberly","Kamila","Keira","Lavender","Lisa","Layla","Lucy","Luna","Lindsay","Leona","Laura","Lily","Lauren","Lousia","Lizzie","Lea","Lydia",
            "Mia","Mary","Marie","Miranda","Michelle","May","Mariah","Mackenzie","Melanie","Melissa","Maggie","Marilyn","Merida","Mirabelle","Molly","Melia","Margot","Megan",
            "Natasha","Nathalie","Naomi","Nancy","Nicolle","Olivia","Orianna","Olenna","Ophelia","Phoebe","Pauline","Petunia","Paige","Paulina","Patricia","Pamela",
            "Quenna","Quincy","Queenie","Rachelle","Rose","Roxanne","Rebecca","Risa","Rosemary","Regina","Rosalia","Ruby","Ruth",
            "Susanna","Sarah","Sophia","Stephanie","Sabrina","Stacy","Suzie","Selena","Summer","Savannah","Samantha","Scarlett","Sally","Tina","Tracy","Tiffany","Teresa","Tyra","Tianna",
            "Vivian","Victoria","Vanessa","Vicky","Valentina","Valeria","Virginia","Violet","Veronica","Wendy","Whitney","Winona","Ximena","Yolanda","Zoe","Zelda","Zuri"};

    private static String[] lastNames = {"Anderson","Albaz","Abbot","Adeline","Ambrose","Armstrong","Allison","Accurso","Amandor","Allen","Alvarez","Atkinson",
            "Baker","Brown","Brenda","Braxton","Bradley","Black","Bailey","Burns","Brooks","Bennett","Bezos","Barret","Bass","Brady","Baston","Boatwright",
            "Clark","Chavez","Carver","Carter","Campbell","Connor","Compton","Coleman","Collins","Cooper","Carlyle","Carlson","Clough","Cromwell",
            "Doe","Dudley","Dawson","Doyle","Duncan","Douglas","Dempsey","Dickson","Dynevor","Evans", "Eaton","Ewing","Ellison","Enoch","Everleigh","Elworthy",
            "Frost","Finley","Fuller","Fleming","Ford","Fitzgerald","Fiennes","Franklin","Fox","Feeney","Gomez","Grant","Gallagher","Green","Gosling","Graham","Gordon","Garrett","Gilbert","Glazer","Gyllenhaal","Garcia",
            "Hughes","Hawkins","Harris","Hood","Hill","Hamilton","Heller","Holland","Harmony","Hunter","Henderson","Harman","Harrington","Hepburn","Henley","Hoover","Ivory","Idella",
            "Jones","Johnson","Jordan","Jenkins","Jensen","Jewett","Jenner","Knight","Kennedy","Klein","Kane","King","Kingston","Keegan","Lennon","Lewis","Lynch","Lee","Levine","Larson","Lopez","Lovibond",
            "Mason","Miller","Morrison","Murray","McClain","McCarthy","McDonald","Murphy","Moore","Marshall","McLaren","Macchio","Madison","Martinez",
            "Nelson","Newton","Norris","Nolan","North","Newman","Navarrete","Netherwood","Olson","Owens","O'brien","O'connor","O'hart","Oxford",
            "Parker","Powell","Patterson","Palmer","Pierce","Payne","Perez","Pitt","Prince","Paltrow","Parrish","Piquet","Quinn","Quentin","Quartermaine",
            "Reynolds","Roman","Rowland","Royston","Ryleigh","Rodriguez","Rivera","Rantzen","Richmond","Rooney","Royle","Reeve","Ryder","Rainford","Reed","Ritchie",
            "Santana","Steward","Smith","Stewart","Solomon","Stanley","Stella","Simon","Schultz","Salem","Strong","Stroll","Trujillo","Turner","Taylor","Tyler","Todd","Thompson","Tolman",
            "Underwood","Upshaw","Upton","Vance","Valdez","Waston","Williams","Winnie","Wheeler","Wood","Wright","Wilson","White","West","Wallen","Wallace","Woolf","Walker","Wu",
            "Xander","Yates","Yeager","York","Yarros","Ziegler","Zimmer"};

    private static String[] middleNames = {"","almond","alex","asa", "brave", "curry", "dove","dale", "everen", "havana", "jubilee","kai","oak","oakley","quince","rhythm","raya","shea","silver","solar","winter"};

    public static int getRandomNumberInRange(int min, int max) {
        if (min >= max) {
            throw new IllegalArgumentException("Max must be greater than min");
        }
        Random random = new Random();
        return random.nextInt((max - min) + 1) + min;
    }

    public static String getRandomUpperAlphanumeric(int numberOfChars) {
        String ALPHANUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        if (numberOfChars < 1) {
            throw new IllegalArgumentException("Number of chars cannot be less than 1");
        }
        String result = "";
        for (int i = 0; i < numberOfChars; i++) {
            int index = getRandomNumberInRange(0,ALPHANUMERIC.length()-1);
            result += ALPHANUMERIC.charAt(index);
        }
        return result;
    }

    public static String getRandomFirstName(String gender){
        Random random = new Random();
        if (gender.equalsIgnoreCase("female")){
            return femaleFirstNames[random.nextInt(femaleFirstNames.length)];
        } else {
            return maleFirstNames[random.nextInt(maleFirstNames.length)];
        }
    }

    public static String getRandomLastName(){
        Random random = new Random();
        return lastNames[random.nextInt(lastNames.length)];
    }

    public static String getRandomMiddleName(){
        Random random = new Random();
        return middleNames[random.nextInt(middleNames.length)];
    }

    public static String getRandomGender(){
        Random random = new Random();
        String[] gender = {"Male", "Female"};
        return gender[random.nextInt(2)];
    }

    public static String getRandomDateOfBirth(boolean isChild){
        String dateOfBirth;
        if (isChild){
            dateOfBirth = DateTimeUtils.getStringRandomDate(LocalDate.now().minusYears(18),LocalDate.now());
        } else {
            dateOfBirth = DateTimeUtils.getStringRandomDate(LocalDate.now().minusYears(70),LocalDate.now().minusYears(18));
        }
        return dateOfBirth;
    }

    public static String getRandomDateOfBirth(int age){
        return DateTimeUtils.getStringRandomDate(LocalDate.now().minusYears(age+1),LocalDate.now().minusYears(age));
    }
}
