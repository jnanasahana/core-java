class SeriesExecutor {
    public static void main(String[] args) {
        
        // s1
        Series s1 = new Series();
        s1.seriesName = "Breaking Bad";
        s1.director = "Vince Gilligan";
        s1.totalSeasons = 5;
        s1.imdbRating = 9.5;

        Episode e1 = new Episode();
        s1.episode = e1;
        e1.episodeNumber = 1;
        e1.title = "Pilot";
        e1.durationMinutes = 58;
        e1.releaseDate = "2008-01-20";
        e1.viewershipMillions = 1.4;
        s1.showSeriesDetails();

        // s2
        Series s2 = new Series();
        s2.seriesName = "Stranger Things";
        s2.director = "Duffer Brothers";
        s2.totalSeasons = 4;
        s2.imdbRating = 8.7;

        Episode e2 = new Episode();
        s2.episode = e2;
        e2.episodeNumber = 1;
        e2.title = "The Vanishing of Will Byers";
        e2.durationMinutes = 50;
        e2.releaseDate = "2016-07-15";
        e2.viewershipMillions = 15.8;
        s2.showSeriesDetails();

        // s3
        Series s3 = new Series();
        s3.seriesName = "The Boys";
        s3.director = "Eric Kripke";
        s3.totalSeasons = 4;
        s3.imdbRating = 8.7;

        Episode e3 = new Episode();
        s3.episode = e3;
        e3.episodeNumber = 8;
        e3.title = "The Name of the Game";
        e3.durationMinutes = 60;
        e3.releaseDate = "2019-07-26";
        e3.viewershipMillions = 8.0;
        s3.showSeriesDetails();

        // s4
        Series s4 = new Series();
        s4.seriesName = "Dark";
        s4.director = "Baran bo Odar";
        s4.totalSeasons = 3;
        s4.imdbRating = 8.7;

        Episode e4 = new Episode();
        s4.episode = e4;
        e4.episodeNumber = 1;
        e4.title = "Secrets";
        e4.durationMinutes = 52;
        e4.releaseDate = "2017-12-01";
        e4.viewershipMillions = 5.5;
        s4.showSeriesDetails();

        // s5
        Series s5 = new Series();
        s5.seriesName = "Mirzapur";
        s5.director = "Karan Anshuman";
        s5.totalSeasons = 3;
        s5.imdbRating = 8.5;

        Episode e5 = new Episode();
        s5.episode = e5;
        e5.episodeNumber = 1;
        e5.title = "Jhandu";
        e5.durationMinutes = 45;
        e5.releaseDate = "2018-11-16";
        e5.viewershipMillions = 20.0;
        s5.showSeriesDetails();

        // s6
        Series s6 = new Series();
        s6.seriesName = "Sacred Games";
        s6.director = "Anurag Kashyap";
        s6.totalSeasons = 2;
        s6.imdbRating = 8.6;

        Episode e6 = new Episode();
        s6.episode = e6;
        e6.episodeNumber = 1;
        e6.title = "Ashwathama";
        e6.durationMinutes = 50;
        e6.releaseDate = "2018-07-06";
        e6.viewershipMillions = 18.0;
        s6.showSeriesDetails();

        // s7
        Series s7 = new Series();
        s7.seriesName = "The Office";
        s7.director = "Greg Daniels";
        s7.totalSeasons = 9;
        s7.imdbRating = 9.0;

        Episode e7 = new Episode();
        s7.episode = e7;
        e7.episodeNumber = 14;
        e7.title = "Stress Relief";
        e7.durationMinutes = 42;
        e7.releaseDate = "2009-02-01";
        e7.viewershipMillions = 22.9;
        s7.showSeriesDetails();

        // s8
        Series s8 = new Series();
        s8.seriesName = "Friends";
        s8.director = "David Crane";
        s8.totalSeasons = 10;
        s8.imdbRating = 8.9;

        Episode e8 = new Episode();
        s8.episode = e8;
        e8.episodeNumber = 24;
        e8.title = "The Last One";
        e8.durationMinutes = 52;
        e8.releaseDate = "2004-05-06";
        e8.viewershipMillions = 52.5;
        s8.showSeriesDetails();

        // s9
        Series s9 = new Series();
        s9.seriesName = "Game of Thrones";
        s9.director = "David Benioff";
        s9.totalSeasons = 8;
        s9.imdbRating = 9.2;

        Episode e9 = new Episode();
        s9.episode = e9;
        e9.episodeNumber = 9;
        e9.title = "Battle of the Bastards";
        e9.durationMinutes = 60;
        e9.releaseDate = "2016-06-19";
        e9.viewershipMillions = 7.6;
        s9.showSeriesDetails();

        // s10
        Series s10 = new Series();
        s10.seriesName = "The Mandalorian";
        s10.director = "Jon Favreau";
        s10.totalSeasons = 3;
        s10.imdbRating = 8.7;

        Episode e10 = new Episode();
        s10.episode = e10;
        e10.episodeNumber = 1;
        e10.title = "Chapter 1";
        e10.durationMinutes = 39;
        e10.releaseDate = "2019-11-12";
        e10.viewershipMillions = 12.0;
        s10.showSeriesDetails();

        // s11
        Series s11 = new Series();
        s11.seriesName = "Money Heist";
        s11.director = "Alex Pina";
        s11.totalSeasons = 5;
        s11.imdbRating = 8.2;

        Episode e11 = new Episode();
        s11.episode = e11;
        e11.episodeNumber = 1;
        e11.title = "Efectuar lo acordado";
        e11.durationMinutes = 47;
        e11.releaseDate = "2017-05-02";
        e11.viewershipMillions = 34.0;
        s11.showSeriesDetails();

        // s12
        Series s12 = new Series();
        s12.seriesName = "The Witcher";
        s12.director = "Lauren Hissrich";
        s12.totalSeasons = 3;
        s12.imdbRating = 8.0;

        Episode e12 = new Episode();
        s12.episode = e12;
        e12.episodeNumber = 1;
        e12.title = "The End's Beginning";
        e12.durationMinutes = 61;
        e12.releaseDate = "2019-12-20";
        e12.viewershipMillions = 76.0;
        s12.showSeriesDetails();

        // s13
        Series s13 = new Series();
        s13.seriesName = "Squid Game";
        s13.director = "Hwang Dong-hyuk";
        s13.totalSeasons = 1;
        s13.imdbRating = 8.0;

        Episode e13 = new Episode();
        s13.episode = e13;
        e13.episodeNumber = 1;
        e13.title = "Red Light, Green Light";
        e13.durationMinutes = 60;
        e13.releaseDate = "2021-09-17";
        e13.viewershipMillions = 111.0;
        s13.showSeriesDetails();

        // s14
        Series s14 = new Series();
        s14.seriesName = "Narcos";
        s14.director = "Chris Brancato";
        s14.totalSeasons = 3;
        s14.imdbRating = 8.8;

        Episode e14 = new Episode();
        s14.episode = e14;
        e14.episodeNumber = 1;
        e14.title = "Descenso";
        e14.durationMinutes = 57;
        e14.releaseDate = "2015-08-28";
        e14.viewershipMillions = 10.0;
        s14.showSeriesDetails();

        // s15
        Series s15 = new Series();
        s15.seriesName = "Succession";
        s15.director = "Jesse Armstrong";
        s15.totalSeasons = 4;
        s15.imdbRating = 8.9;

        Episode e15 = new Episode();
        s15.episode = e15;
        e15.episodeNumber = 10;
        e15.title = "With Open Eyes";
        e15.durationMinutes = 88;
        e15.releaseDate = "2023-05-28";
        e15.viewershipMillions = 2.9;
        s15.showSeriesDetails();

        // s16
        Series s16 = new Series();
        s16.seriesName = "The Bear";
        s16.director = "Christopher Storer";
        s16.totalSeasons = 2;
        s16.imdbRating = 8.6;

        Episode e16 = new Episode();
        s16.episode = e16;
        e16.episodeNumber = 7;
        e16.title = "Review";
        e16.durationMinutes = 20;
        e16.releaseDate = "2022-06-23";
        e16.viewershipMillions = 1.5;
        s16.showSeriesDetails();

        // s17
        Series s17 = new Series();
        s17.seriesName = "Panchayat";
        s17.director = "Deepak Mishra";
        s17.totalSeasons = 3;
        s17.imdbRating = 8.9;

        Episode e17 = new Episode();
        s17.episode = e17;
        e17.episodeNumber = 1;
        e17.title = "Gram Panchayat Phulera";
        e17.durationMinutes = 35;
        e17.releaseDate = "2020-04-03";
        e17.viewershipMillions = 15.0;
        s17.showSeriesDetails();

        // s18
        Series s18 = new Series();
        s18.seriesName = "Family Man";
        s18.director = "Raj & DK";
        s18.totalSeasons = 2;
        s18.imdbRating = 8.7;

        Episode e18 = new Episode();
        s18.episode = e18;
        e18.episodeNumber = 1;
        e18.title = "The Guy";
        e18.durationMinutes = 48;
        e18.releaseDate = "2019-09-20";
        e18.viewershipMillions = 12.0;
        s18.showSeriesDetails();

        // s19
        Series s19 = new Series();
        s19.seriesName = "Scam 1992";
        s19.director = "Hansal Mehta";
        s19.totalSeasons = 1;
        s19.imdbRating = 9.3;

        Episode e19 = new Episode();
        s19.episode = e19;
        e19.episodeNumber = 1;
        e19.title = "Risk Hai Toh Ishq Hai";
        e19.durationMinutes = 55;
        e19.releaseDate = "2020-10-09";
        e19.viewershipMillions = 25.0;
        s19.showSeriesDetails();

        // s20
        Series s20 = new Series();
        s20.seriesName = "Chernobyl";
        s20.director = "Johan Renck";
        s20.totalSeasons = 1;
        s20.imdbRating = 9.4;

        Episode e20 = new Episode();
        s20.episode = e20;
        e20.episodeNumber = 1;
        e20.title = "1:23:45";
        e20.durationMinutes = 59;
        e20.releaseDate = "2019-05-06";
        e20.viewershipMillions = 8.0;
        s20.showSeriesDetails();

        // s21
        Series s21 = new Series();
        s21.seriesName = "Better Call Saul";
        s21.director = "Vince Gilligan";
        s21.totalSeasons = 6;
        s21.imdbRating = 9.0;

        Episode e21 = new Episode();
        s21.episode = e21;
        e21.episodeNumber = 13;
        e21.title = "Saul Gone";
        e21.durationMinutes = 69;
        e21.releaseDate = "2022-08-15";
        e21.viewershipMillions = 1.8;
        s21.showSeriesDetails();

        // s22
        Series s22 = new Series();
        s22.seriesName = "The Last of Us";
        s22.director = "Craig Mazin";
        s22.totalSeasons = 1;
        s22.imdbRating = 8.8;

        Episode e22 = new Episode();
        s22.episode = e22;
        e22.episodeNumber = 3;
        e22.title = "Long, Long Time";
        e22.durationMinutes = 75;
        e22.releaseDate = "2023-01-29";
        e22.viewershipMillions = 6.4;
        s22.showSeriesDetails();

        // s23
        Series s23 = new Series();
        s23.seriesName = "Sherlock";
        s23.director = "Mark Gatiss";
        s23.totalSeasons = 4;
        s23.imdbRating = 9.1;

        Episode e23 = new Episode();
        s23.episode = e23;
        e23.episodeNumber = 1;
        e23.title = "A Study in Pink";
        e23.durationMinutes = 88;
        e23.releaseDate = "2010-07-25";
        e23.viewershipMillions = 9.2;
        s23.showSeriesDetails();

        // s24
        Series s24 = new Series();
        s24.seriesName = "Peaky Blinders";
        s24.director = "Steven Knight";
        s24.totalSeasons = 6;
        s24.imdbRating = 8.8;

        Episode e24 = new Episode();
        s24.episode = e24;
        e24.episodeNumber = 6;
        e24.title = "Lock and Key";
        e24.durationMinutes = 81;
        e24.releaseDate = "2022-04-03";
        e24.viewershipMillions = 4.0;
        s24.showSeriesDetails();

        // s25
        Series s25 = new Series();
        s25.seriesName = "Black Mirror";
        s25.director = "Charlie Brooker";
        s25.totalSeasons = 6;
        s25.imdbRating = 8.7;

        Episode e25 = new Episode();
        s25.episode = e25;
        e25.episodeNumber = 1;
        e25.title = "Nosedive";
        e25.durationMinutes = 63;
        e25.releaseDate = "2016-10-21";
        e25.viewershipMillions = 5.0;
        s25.showSeriesDetails();

        // s26
        Series s26 = new Series();
        s26.seriesName = "Ted Lasso";
        s26.director = "Jason Sudeikis";
        s26.totalSeasons = 3;
        s26.imdbRating = 8.8;

        Episode e26 = new Episode();
        s26.episode = e26;
        e26.episodeNumber = 12;
        e26.title = "So Long, Farewell";
        e26.durationMinutes = 75;
        e26.releaseDate = "2023-05-31";
        e26.viewershipMillions = 1.0;
        s26.showSeriesDetails();

        // s27
        Series s27 = new Series();
        s27.seriesName = "House of the Dragon";
        s27.director = "Ryan Condal";
        s27.totalSeasons = 1;
        s27.imdbRating = 8.4;

        Episode e27 = new Episode();
        s27.episode = e27;
        e27.episodeNumber = 1;
        e27.title = "The Heirs of the Dragon";
        e27.durationMinutes = 66;
        e27.releaseDate = "2022-08-21";
        e27.viewershipMillions = 10.0;
        s27.showSeriesDetails();

        // s28
        Series s28 = new Series();
        s28.seriesName = "Mindhunter";
        s28.director = "Joe Penhall";
        s28.totalSeasons = 2;
        s28.imdbRating = 8.6;

        Episode e28 = new Episode();
        s28.episode = e28;
        e28.episodeNumber = 1;
        e28.title = "Episode 1";
        e28.durationMinutes = 60;
        e28.releaseDate = "2017-10-13";
        e28.viewershipMillions = 4.2;
        s28.showSeriesDetails();

        // s29
        Series s29 = new Series();
        s29.seriesName = "Silo";
        s29.director = "Graham Yost";
        s29.totalSeasons = 1;
        s29.imdbRating = 8.1;

        Episode e29 = new Episode();
        s29.episode = e29;
        e29.episodeNumber = 1;
        e29.title = "Freedom Day";
        e29.durationMinutes = 60;
        e29.releaseDate = "2023-05-05";
        e29.viewershipMillions = 3.0;
        s29.showSeriesDetails();
    }
}