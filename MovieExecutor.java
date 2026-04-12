class MovieExecutor {
    public static void main(String[] args) {
        
        // m1
        Movie m1 = new Movie();
        m1.movieName = "Inception";
        m1.director = "Christopher Nolan";
        m1.genre = "Sci-Fi";
        m1.budget = 160;
        m1.rating = 8.8;
		
        Actor a1 = new Actor();
		m1.actor = a1;
        a1.actorName = "Leonardo DiCaprio";
        a1.age = 49;
        a1.nationality = "American";
        a1.totalMovies = 45;
        
        m1.showMovieDetails();

        // m2
        Movie m2 = new Movie();
        m2.movieName = "KGF Chapter 2";
        m2.director = "Prashanth Neel";
        m2.genre = "Action";
        m2.budget = 100;
        m2.rating = 8.3;
		
        Actor a2 = new Actor();
		m2.actor = a2;
        a2.actorName = "Yash";
        a2.age = 38;
        a2.nationality = "Indian";
        a2.totalMovies = 20;
        
        m2.showMovieDetails();

        // m3
        Movie m3 = new Movie();
        m3.movieName = "The Dark Knight";
        m3.director = "Christopher Nolan";
        m3.genre = "Action";
        m3.budget = 185;
        m3.rating = 9.0;
		
        Actor a3 = new Actor();
		m3.actor = a3;
        a3.actorName = "Christian Bale";
        a3.age = 50;
        a3.nationality = "British";
        a3.totalMovies = 55;
        
        m3.showMovieDetails();

        // m4
        Movie m4 = new Movie();
        m4.movieName = "RRR";
        m4.director = "S.S. Rajamouli";
        m4.genre = "Drama";
        m4.budget = 550;
        m4.rating = 7.8;
		
        Actor a4 = new Actor();
		m4.actor = a4;
        a4.actorName = "Ram Charan";
        a4.age = 39;
        a4.nationality = "Indian";
        a4.totalMovies = 15;
        
        m4.showMovieDetails();

        // m5
        Movie m5 = new Movie();
        m5.movieName = "Interstellar";
        m5.director = "Christopher Nolan";
        m5.genre = "Sci-Fi";
        m5.budget = 165;
        m5.rating = 8.7;
		
        Actor a5 = new Actor();
		m5.actor = a5;
        a5.actorName = "Matthew McConaughey";
        a5.age = 54;
        a5.nationality = "American";
        a5.totalMovies = 50;
        
        m5.showMovieDetails();

        // m6
        Movie m6 = new Movie();
        m6.movieName = "Pathaan";
        m6.director = "Siddharth Anand";
        m6.genre = "Thriller";
        m6.budget = 250;
        m6.rating = 6.0;
		
        Actor a6 = new Actor();
		m6.actor = a6;
        a6.actorName = "Shah Rukh Khan";
        a6.age = 58;
        a6.nationality = "Indian";
        a6.totalMovies = 90;
        
        m6.showMovieDetails();

        // m7
        Movie m7 = new Movie();
        m7.movieName = "Gladiator";
        m7.director = "Ridley Scott";
        m7.genre = "History";
        m7.budget = 103;
        m7.rating = 8.5;
		
        Actor a7 = new Actor();
		m7.actor = a7;
        a7.actorName = "Russell Crowe";
        a7.age = 60;
        a7.nationality = "New Zealander";
        a7.totalMovies = 60;
        
        m7.showMovieDetails();

        // m8
        Movie m8 = new Movie();
        m8.movieName = "Bahubali";
        m8.director = "S.S. Rajamouli";
        m8.genre = "Epic";
        m8.budget = 180;
        m8.rating = 8.0;
		
        Actor a8 = new Actor();
		m8.actor = a8;
        a8.actorName = "Prabhas";
        a8.age = 44;
        a8.nationality = "Indian";
        a8.totalMovies = 22;
        
        m8.showMovieDetails();

        // m9
        Movie m9 = new Movie();
        m9.movieName = "Top Gun: Maverick";
        m9.director = "Joseph Kosinski";
        m9.genre = "Action";
        m9.budget = 170;
        m9.rating = 8.3;
		
        Actor a9 = new Actor();
		m9.actor = a9;
        a9.actorName = "Tom Cruise";
        a9.age = 61;
        a9.nationality = "American";
        a9.totalMovies = 50;
        
        m9.showMovieDetails();

        // m10
        Movie m10 = new Movie();
        m10.movieName = "Kantarak";
        m10.director = "Rishab Shetty";
        m10.genre = "Folklore";
        m10.budget = 16;
        m10.rating = 8.2;
		
        Actor a10 = new Actor();
		m10.actor = a10;
        a10.actorName = "Rishab Shetty";
        a10.age = 40;
        a10.nationality = "Indian";
        a10.totalMovies = 12;
        
        m10.showMovieDetails();

        // m11
        Movie m11 = new Movie();
        m11.movieName = "The Godfather";
        m11.director = "Francis Coppola";
        m11.genre = "Crime";
        m11.budget = 6;
        m11.rating = 9.2;
		
        Actor a11 = new Actor();
		m11.actor = a11;
        a11.actorName = "Marlon Brando";
        a11.age = 80;
        a11.nationality = "American";
        a11.totalMovies = 40;
        
        m11.showMovieDetails();

        // m12
        Movie m12 = new Movie();
        m12.movieName = "Vikram";
        m12.director = "Lokesh Kanagaraj";
        m12.genre = "Action";
        m12.budget = 120;
        m12.rating = 8.3;
		
        Actor a12 = new Actor();
		m12.actor = a12;
        a12.actorName = "Kamal Haasan";
        a12.age = 69;
        a12.nationality = "Indian";
        a12.totalMovies = 230;
        
        m12.showMovieDetails();

        // m13
        Movie m13 = new Movie();
        m13.movieName = "Mission Impossible";
        m13.director = "Christopher McQuarrie";
        m13.genre = "Action";
        m13.budget = 290;
        m13.rating = 7.7;
		
        Actor a13 = new Actor();
		m13.actor = a13;
        a13.actorName = "Tom Cruise";
        a13.age = 61;
        a13.nationality = "American";
        a13.totalMovies = 52;
        
        m13.showMovieDetails();

        // m14
        Movie m14 = new Movie();
        m14.movieName = "Pushpa";
        m14.director = "Sukumar";
        m14.genre = "Action";
        m14.budget = 200;
        m14.rating = 7.6;
		
        Actor a14 = new Actor();
		m14.actor = a14;
        a14.actorName = "Allu Arjun";
        a14.age = 42;
        a14.nationality = "Indian";
        a14.totalMovies = 20;
        
        m14.showMovieDetails();

        // m15
        Movie m15 = new Movie();
        m15.movieName = "Dangal";
        m15.director = "Nitesh Tiwari";
        m15.genre = "Sports";
        m15.budget = 70;
        m15.rating = 8.3;
		
        Actor a15 = new Actor();
		m15.actor = a15;
        a15.actorName = "Aamir Khan";
        a15.age = 59;
        a15.nationality = "Indian";
        a15.totalMovies = 50;
        
        m15.showMovieDetails();

        // m16
        Movie m16 = new Movie();
        m16.movieName = "Joker";
        m16.director = "Todd Phillips";
        m16.genre = "Drama";
        m16.budget = 55;
        m16.rating = 8.4;
		
        Actor a16 = new Actor();
		m16.actor = a16;
        a16.actorName = "Joaquin Phoenix";
        a16.age = 49;
        a16.nationality = "American";
        a16.totalMovies = 40;
        
        m16.showMovieDetails();

        // m17
        Movie m17 = new Movie();
        m17.movieName = "Jai Bhim";
        m17.director = "T. J. Gnanavel";
        m17.genre = "Legal";
        m17.budget = 10;
        m17.rating = 8.8;
		
        Actor a17 = new Actor();
		m17.actor = a17;
        a17.actorName = "Suriya";
        a17.age = 48;
        a17.nationality = "Indian";
        a17.totalMovies = 42;
        
        m17.showMovieDetails();

        // m18
        Movie m18 = new Movie();
        m18.movieName = "Pulp Fiction";
        m18.director = "Quentin Tarantino";
        m18.genre = "Crime";
        m18.budget = 8;
        m18.rating = 8.9;
		
        Actor a18 = new Actor();
		m18.actor = a18;
        a18.actorName = "Samuel L. Jackson";
        a18.age = 75;
        a18.nationality = "American";
        a18.totalMovies = 150;
        
        m18.showMovieDetails();

        // m19
        Movie m19 = new Movie();
        m19.movieName = "Lucifer";
        m19.director = "Prithviraj";
        m19.genre = "Political";
        m19.budget = 30;
        m19.rating = 7.5;
		
        Actor a19 = new Actor();
		m19.actor = a19;
        a19.actorName = "Mohanlal";
        a19.age = 63;
        a19.nationality = "Indian";
        a19.totalMovies = 350;
        
        m19.showMovieDetails();

        // m20
        Movie m20 = new Movie();
        m20.movieName = "Titanic";
        m20.director = "James Cameron";
        m20.genre = "Romance";
        m20.budget = 200;
        m20.rating = 7.9;
		
        Actor a20 = new Actor();
		m20.actor = a20;
        a20.actorName = "Leonardo DiCaprio";
        a20.age = 49;
        a20.nationality = "American";
        a20.totalMovies = 45;
        
        m20.showMovieDetails();

        // m21
        Movie m21 = new Movie();
        m21.movieName = "Drishyam";
        m21.director = "Jeethu Joseph";
        m21.genre = "Thriller";
        m21.budget = 5;
        m21.rating = 8.6;
		
        Actor a21 = new Actor();
		m21.actor = a21;
        a21.actorName = "Ajay Devgn";
        a21.age = 55;
        a21.nationality = "Indian";
        a21.totalMovies = 100;
        
        m21.showMovieDetails();

        // m22
        Movie m22 = new Movie();
        m22.movieName = "Oppenheimer";
        m22.director = "Christopher Nolan";
        m22.genre = "Biography";
        m22.budget = 100;
        m22.rating = 8.4;
		
        Actor a22 = new Actor();
		m22.actor = a22;
        a22.actorName = "Cillian Murphy";
        a22.age = 47;
        a22.nationality = "Irish";
        a22.totalMovies = 40;
        
        m22.showMovieDetails();

        // m23
        Movie m23 = new Movie();
        m23.movieName = "Sivaji";
        m23.director = "S. Shankar";
        m23.genre = "Masala";
        m23.budget = 60;
        m23.rating = 7.5;
		
        Actor a23 = new Actor();
		m23.actor = a23;
        a23.actorName = "Rajinikanth";
        a23.age = 73;
        a23.nationality = "Indian";
        a23.totalMovies = 170;
        
        m23.showMovieDetails();

        // m24
        Movie m24 = new Movie();
        m24.movieName = "Django Unchained";
        m24.director = "Quentin Tarantino";
        m24.genre = "Western";
        m24.budget = 100;
        m24.rating = 8.5;
		
        Actor a24 = new Actor();
		m24.actor = a24;
        a24.actorName = "Jamie Foxx";
        a24.age = 56;
        a24.nationality = "American";
        a24.totalMovies = 40;
        
        m24.showMovieDetails();

        // m25
        Movie m25 = new Movie();
        m25.movieName = "Lagaan";
        m25.director = "Ashutosh Gowariker";
        m25.genre = "Sports";
        m25.budget = 25;
        m25.rating = 8.1;
		
        Actor a25 = new Actor();
		m25.actor = a25;
        a25.actorName = "Aamir Khan";
        a25.age = 59;
        a25.nationality = "Indian";
        a25.totalMovies = 50;
        
        m25.showMovieDetails();

        // m26
        Movie m26 = new Movie();
        m26.movieName = "Avatar";
        m26.director = "James Cameron";
        m26.genre = "Sci-Fi";
        m26.budget = 237;
        m26.rating = 7.9;
		
        Actor a26 = new Actor();
		m26.actor = a26;
        a26.actorName = "Sam Worthington";
        a26.age = 47;
        a26.nationality = "Australian";
        a26.totalMovies = 35;
        
        m26.showMovieDetails();

        // m27
        Movie m27 = new Movie();
        m27.movieName = "Sarkar";
        m27.director = "A.R. Murugadoss";
        m27.genre = "Political";
        m27.budget = 110;
        m27.rating = 6.8;
		
        Actor a27 = new Actor();
		m27.actor = a27;
        a27.actorName = "Vijay";
        a27.age = 49;
        a27.nationality = "Indian";
        a27.totalMovies = 68;
        
        m27.showMovieDetails();

        // m28
        Movie m28 = new Movie();
        m28.movieName = "The Revenant";
        m28.director = "Alejandro Iñárritu";
        m28.genre = "Adventure";
        m28.budget = 135;
        m28.rating = 8.0;
		
        Actor a28 = new Actor();
		m28.actor = a28;
        a28.actorName = "Tom Hardy";
        a28.age = 46;
        a28.nationality = "British";
        a28.totalMovies = 48;
        
        m28.showMovieDetails();

        // m29
        Movie m29 = new Movie();
        m29.movieName = "Master";
        m29.director = "Lokesh Kanagaraj";
        m29.genre = "Action";
        m29.budget = 135;
        m29.rating = 7.3;
		
        Actor a29 = new Actor();
		m29.actor = a29;
        a29.actorName = "Vijay Sethupathi";
        a29.age = 46;
        a29.nationality = "Indian";
        a29.totalMovies = 55;
        
        m29.showMovieDetails();
    }
}