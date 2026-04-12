class PodCastExecutor {
    public static void main(String[] args) {
        
        // pc1
        PodCast pc1 = new PodCast();
        pc1.showTitle = "The Joe Rogan Experience"; pc1.hostName = "Joe Rogan"; pc1.episodeNumber = 2100; pc1.durationMinutes = 185.0; pc1.platform = "Spotify";
        Guest g1 = new Guest(); g1.guestName = "Elon Musk"; g1.occupation = "Tech Mogul"; g1.socialMediaHandle = "@elonmusk"; g1.followersCount = 180000000; g1.topicOfExpertise = "Future of AI";
        pc1.guest = g1; pc1.showEpisodeDetails();

        // pc2
        PodCast pc2 = new PodCast();
        pc2.showTitle = "The Ranveer Show"; pc2.hostName = "Ranveer Allahbadia"; pc2.episodeNumber = 450; pc2.durationMinutes = 90.0; pc2.platform = "YouTube";
        Guest g2 = new Guest(); g2.guestName = "Ratan Tata"; g2.occupation = "Industrialist"; g2.socialMediaHandle = "@ratantata"; g2.followersCount = 10000000; g2.topicOfExpertise = "Nation Building";
        pc2.guest = g2; pc2.showEpisodeDetails();

        // pc3
        PodCast pc3 = new PodCast();
        pc3.showTitle = "On Purpose"; pc3.hostName = "Jay Shetty"; pc3.episodeNumber = 320; pc3.durationMinutes = 65.5; pc3.platform = "Apple Podcasts";
        Guest g3 = new Guest(); g3.guestName = "Selena Gomez"; g3.occupation = "Singer/Actor"; g3.socialMediaHandle = "@selenagomez"; g3.followersCount = 420000000; g3.topicOfExpertise = "Mental Health";
        pc3.guest = g3; pc3.showEpisodeDetails();

        // pc4
        PodCast pc4 = new PodCast();
        pc4.showTitle = "Huberman Lab"; pc4.hostName = "Andrew Huberman"; pc4.episodeNumber = 150; pc4.durationMinutes = 130.0; pc4.platform = "Spotify";
        Guest g4 = new Guest(); g4.guestName = "Dr. Matthew Walker"; g4.occupation = "Sleep Scientist"; g4.socialMediaHandle = "@sleepdiplomat"; g4.followersCount = 1500000; g4.topicOfExpertise = "Circadian Rhythms";
        pc4.guest = g4; pc4.showEpisodeDetails();

        // pc5
        PodCast pc5 = new PodCast();
        pc5.showTitle = "The Diary Of A CEO"; pc5.hostName = "Steven Bartlett"; pc5.episodeNumber = 280; pc5.durationMinutes = 110.0; pc5.platform = "YouTube";
        Guest g5 = new Guest(); g5.guestName = "Jordan Peterson"; g5.occupation = "Psychologist"; g5.socialMediaHandle = "@jordanpeterson"; g5.followersCount = 5000000; g5.topicOfExpertise = "Meaning of Life";
        pc5.guest = g5; pc5.showEpisodeDetails();

        // pc6
        PodCast pc6 = new PodCast();
        pc6.showTitle = "Modern Wisdom"; pc6.hostName = "Chris Williamson"; pc6.episodeNumber = 700; pc6.durationMinutes = 85.0; pc6.platform = "Spotify";
        Guest g6 = new Guest(); g6.guestName = "David Goggins"; g6.occupation = "Navy SEAL"; g6.socialMediaHandle = "@davidgoggins"; g6.followersCount = 10000000; g6.topicOfExpertise = "Mental Toughness";
        pc6.guest = g6; pc6.showEpisodeDetails();

        // pc7
        PodCast pc7 = new PodCast();
        pc7.showTitle = "Lex Fridman Podcast"; pc7.hostName = "Lex Fridman"; pc7.episodeNumber = 400; pc7.durationMinutes = 240.0; pc7.platform = "YouTube";
        Guest g7 = new Guest(); g7.guestName = "Sam Altman"; g7.occupation = "CEO OpenAI"; g7.socialMediaHandle = "@sama"; g7.followersCount = 3000000; g7.topicOfExpertise = "Artificial General Intelligence";
        pc7.guest = g7; pc7.showEpisodeDetails();

        // pc8
        PodCast pc8 = new PodCast();
        pc8.showTitle = "Masters of Scale"; pc8.hostName = "Reid Hoffman"; pc8.episodeNumber = 120; pc8.durationMinutes = 45.0; pc8.platform = "Apple Podcasts";
        Guest g8 = new Guest(); g8.guestName = "Brian Chesky"; g8.occupation = "CEO Airbnb"; g8.socialMediaHandle = "@bchesky"; g8.followersCount = 600000; g8.topicOfExpertise = "Hypergrowth";
        pc8.guest = g8; pc8.showEpisodeDetails();

        // pc9
        PodCast pc9 = new PodCast();
        pc9.showTitle = "Mythology"; pc9.hostName = "Vanessa Richardson"; pc9.episodeNumber = 90; pc9.durationMinutes = 40.0; pc9.platform = "Spotify";
        Guest g9 = new Guest(); g9.guestName = "Devdutt Pattanaik"; g9.occupation = "Mythologist"; g9.socialMediaHandle = "@devduttmyth"; g9.followersCount = 900000; g9.topicOfExpertise = "Indian Folklore";
        pc9.guest = g9; pc9.showEpisodeDetails();

        // pc10
        PodCast pc10 = new PodCast();
        pc10.showTitle = "Waveform"; pc10.hostName = "Marques Brownlee"; pc10.episodeNumber = 200; pc10.durationMinutes = 75.0; pc10.platform = "YouTube";
        Guest g10 = new Guest(); g10.guestName = "Mark Zuckerberg"; g10.occupation = "CEO Meta"; g10.socialMediaHandle = "@zuck"; g10.followersCount = 13000000; g10.topicOfExpertise = "The Metaverse";
        pc10.guest = g10; pc10.showEpisodeDetails();

        // pc11
        PodCast pc11 = new PodCast();
        pc11.showTitle = "Finshots Daily"; pc11.hostName = "Shrehith K"; pc11.episodeNumber = 1000; pc11.durationMinutes = 10.0; pc11.platform = "Spotify";
        Guest g11 = new Guest(); g11.guestName = "Nithin Kamath"; g11.occupation = "CEO Zerodha"; g11.socialMediaHandle = "@nithinkamath"; g11.followersCount = 1200000; g11.topicOfExpertise = "Stock Markets";
        pc11.guest = g11; pc11.showEpisodeDetails();

        // pc12
        PodCast pc12 = new PodCast();
        pc12.showTitle = "Conan O'Brien Needs a Friend"; pc12.hostName = "Conan O'Brien"; pc12.episodeNumber = 250; pc12.durationMinutes = 60.0; pc12.platform = "SiriusXM";
        Guest g12 = new Guest(); g12.guestName = "Tom Hanks"; g12.occupation = "Actor"; g12.socialMediaHandle = "@tomhanks"; g12.followersCount = 9000000; g12.topicOfExpertise = "Film Career";
        pc12.guest = g12; pc12.showEpisodeDetails();

        // pc13
        PodCast pc13 = new PodCast();
        pc13.showTitle = "Anything Goes"; pc13.hostName = "Emma Chamberlain"; pc13.episodeNumber = 180; pc13.durationMinutes = 55.0; pc13.platform = "Spotify";
        Guest g13 = new Guest(); g13.guestName = "Kendall Jenner"; g13.occupation = "Model"; g13.socialMediaHandle = "@kendalljenner"; g13.followersCount = 290000000; g13.topicOfExpertise = "Life in Limelight";
        pc13.guest = g13; pc13.showEpisodeDetails();

        // pc14
        PodCast pc14 = new PodCast();
        pc14.showTitle = "Mindset Mentor"; pc14.hostName = "Rob Dial"; pc14.episodeNumber = 850; pc14.durationMinutes = 20.0; pc14.platform = "Apple Podcasts";
        Guest g14 = new Guest(); g14.guestName = "Tony Robbins"; g14.occupation = "Life Coach"; g14.socialMediaHandle = "@tonyrobbins"; g14.followersCount = 7000000; g14.topicOfExpertise = "Success Mindset";
        pc14.guest = g14; pc14.showEpisodeDetails();

        // pc15
        PodCast pc15 = new PodCast();
        pc15.showTitle = "SmartLess"; pc15.hostName = "Jason Bateman"; pc15.episodeNumber = 160; pc15.durationMinutes = 50.0; pc15.platform = "Amazon Music";
        Guest g15 = new Guest(); g15.guestName = "Barack Obama"; g15.occupation = "Former President"; g15.socialMediaHandle = "@barackobama"; g15.followersCount = 130000000; g15.topicOfExpertise = "Leadership";
        pc15.guest = g15; pc15.showEpisodeDetails();

        // pc16
        PodCast pc16 = new PodCast();
        pc16.showTitle = "Founders"; pc16.hostName = "David Senra"; pc16.episodeNumber = 330; pc16.durationMinutes = 70.0; pc16.platform = "Overcast";
        Guest g16 = new Guest(); g16.guestName = "Steve Jobs (Archives)"; g16.occupation = "Visionary"; g16.socialMediaHandle = "N/A"; g16.followersCount = 0; g16.topicOfExpertise = "Design Thinking";
        pc16.guest = g16; pc16.showEpisodeDetails();

        // pc17
        PodCast pc17 = new PodCast();
        pc17.showTitle = "How I Built This"; pc17.hostName = "Guy Raz"; pc17.episodeNumber = 420; pc17.durationMinutes = 58.0; pc17.platform = "NPR";
        Guest g17 = new Guest(); g17.guestName = "Sara Blakely"; g17.occupation = "Founder Spanx"; g17.socialMediaHandle = "@sarablakely"; g17.followersCount = 800000; g17.topicOfExpertise = "Resilience";
        pc17.guest = g17; pc17.showEpisodeDetails();

        // pc18
        PodCast pc18 = new PodCast();
        pc18.showTitle = "Impact Theory"; pc18.hostName = "Tom Bilyeu"; pc18.episodeNumber = 500; pc18.durationMinutes = 95.0; pc18.platform = "YouTube";
        Guest g18 = new Guest(); g18.guestName = "Ray Dalio"; g18.occupation = "Investor"; g18.socialMediaHandle = "@raydalio"; g18.followersCount = 1100000; g18.topicOfExpertise = "Economic Principles";
        pc18.guest = g18; pc18.showEpisodeDetails();

        // pc19
        PodCast pc19 = new PodCast();
        pc19.showTitle = "PBD Podcast"; pc19.hostName = "Patrick Bet-David"; pc19.episodeNumber = 310; pc19.durationMinutes = 140.0; pc19.platform = "YouTube";
        Guest g19 = new Guest(); g19.guestName = "Robert Kiyosaki"; g19.occupation = "Author"; g19.socialMediaHandle = "@therealkiyosaki"; g19.followersCount = 2500000; g19.topicOfExpertise = "Financial Literacy";
        pc19.guest = g19; pc19.showEpisodeDetails();

        // pc20
        PodCast pc20 = new PodCast();
        pc20.showTitle = "Drink Champs"; pc20.hostName = "N.O.R.E."; pc20.episodeNumber = 350; pc20.durationMinutes = 180.0; pc20.platform = "Revolt TV";
        Guest g20 = new Guest(); g20.guestName = "Kanye West"; g20.occupation = "Artist"; g20.socialMediaHandle = "@ye"; g20.followersCount = 35000000; g20.topicOfExpertise = "Music Production";
        pc20.guest = g20; pc20.showEpisodeDetails();

        // pc21
        PodCast pc21 = new PodCast();
        pc21.showTitle = "70mm"; pc21.hostName = "Pawan"; pc21.episodeNumber = 45; pc21.durationMinutes = 100.0; pc21.platform = "Spotify";
        Guest g21 = new Guest(); g21.guestName = "SS Rajamouli"; g21.occupation = "Director"; g21.socialMediaHandle = "@ssrajamouli"; g21.followersCount = 7000000; g21.topicOfExpertise = "Epic Storytelling";
        pc21.guest = g21; pc21.showEpisodeDetails();

        // pc22
        PodCast pc22 = new PodCast();
        pc22.showTitle = "Unlocking Us"; pc22.hostName = "Brené Brown"; pc22.episodeNumber = 95; pc22.durationMinutes = 52.0; pc22.platform = "Spotify";
        Guest g22 = new Guest(); g22.guestName = "Elizabeth Gilbert"; g22.occupation = "Author"; g22.socialMediaHandle = "@elizabeth_gilbert_writer"; g22.followersCount = 1200000; g22.topicOfExpertise = "Big Magic";
        pc22.guest = g22; pc22.showEpisodeDetails();

        // pc23
        PodCast pc23 = new PodCast();
        pc23.showTitle = "The Tim Ferriss Show"; pc23.hostName = "Tim Ferriss"; pc23.episodeNumber = 680; pc23.durationMinutes = 115.0; pc23.platform = "Apple Podcasts";
        Guest g23 = new Guest(); g23.guestName = "Naval Ravikant"; g23.occupation = "Philosopher Investor"; g23.socialMediaHandle = "@naval"; g23.followersCount = 2300000; g23.topicOfExpertise = "Happiness and Wealth";
        pc23.guest = g23; pc23.showEpisodeDetails();

        // pc24
        PodCast pc24 = new PodCast();
        pc24.showTitle = "Working It Out"; pc24.hostName = "Mike Birbiglia"; pc24.episodeNumber = 88; pc24.durationMinutes = 62.0; pc24.platform = "Spotify";
        Guest g24 = new Guest(); g24.guestName = "Jerry Seinfeld"; g24.occupation = "Comedian"; g24.socialMediaHandle = "@jerryseinfeld"; g24.followersCount = 1400000; g24.topicOfExpertise = "Craft of Comedy";
        pc24.guest = g24; pc24.showEpisodeDetails();

        // pc25
        PodCast pc25 = new PodCast();
        pc25.showTitle = "Armchair Expert"; pc25.hostName = "Dax Shepard"; pc25.episodeNumber = 520; pc25.durationMinutes = 125.0; pc25.platform = "Spotify";
        Guest g25 = new Guest(); g25.guestName = "Bill Gates"; g25.occupation = "Philanthropist"; g25.socialMediaHandle = "@billgates"; g25.followersCount = 63000000; g25.topicOfExpertise = "Climate Change";
        pc25.guest = g25; pc25.showEpisodeDetails();

        // pc26
        PodCast pc26 = new PodCast();
        pc26.showTitle = "Call Her Daddy"; pc26.hostName = "Alex Cooper"; pc26.episodeNumber = 220; pc26.durationMinutes = 70.0; pc26.platform = "Spotify";
        Guest g26 = new Guest(); g26.guestName = "Miley Cyrus"; g26.occupation = "Pop Star"; g26.socialMediaHandle = "@mileycyrus"; g26.followersCount = 210000000; g26.topicOfExpertise = "Authenticity";
        pc26.guest = g26; pc26.showEpisodeDetails();

        // pc27
        PodCast pc27 = new PodCast();
        pc27.showTitle = "WTF with Marc Maron"; pc27.hostName = "Marc Maron"; pc27.episodeNumber = 1450; pc27.durationMinutes = 88.0; pc27.platform = "Apple Podcasts";
        Guest g27 = new Guest(); g27.guestName = "Cillian Murphy"; g27.occupation = "Actor"; g27.socialMediaHandle = "N/A"; g27.followersCount = 0; g27.topicOfExpertise = "Acting Process";
        pc27.guest = g27; pc27.showEpisodeDetails();

        // pc28
        PodCast pc28 = new PodCast();
        pc28.showTitle = "My First Million"; pc28.hostName = "Sam Parr"; pc28.episodeNumber = 400; pc28.durationMinutes = 55.0; pc28.platform = "YouTube";
        Guest g28 = new Guest(); g28.guestName = "Sahil Bloom"; g28.occupation = "Content Creator"; g28.socialMediaHandle = "@sahilbloom"; g28.followersCount = 1000000; g28.topicOfExpertise = "Wealth Creation";
        pc28.guest = g28; pc28.showEpisodeDetails();

        // pc29
        PodCast pc29 = new PodCast();
        pc29.showTitle = "Hidden Brain"; pc29.hostName = "Shankar Vedantam"; pc29.episodeNumber = 300; pc29.durationMinutes = 48.0; pc29.platform = "NPR";
        Guest g29 = new Guest(); g29.guestName = "Daniel Kahneman"; g29.occupation = "Nobel Laureate"; g29.socialMediaHandle = "N/A"; g29.followersCount = 0; g29.topicOfExpertise = "Behavioral Economics";
        pc29.guest = g29; pc29.showEpisodeDetails();
    }
}