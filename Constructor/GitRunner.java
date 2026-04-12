class GitRunner{
	
	public static void main(String[] args){
		
		Git git = new Git();
		
		git.gitId = 101;
		git.gitName = "Github";
		
		Repository repo = new Repository();
		repo.repoId = 1;
		repo.repoName = "AI-Poject";
		
		git.createRepository(repo);
		
		git.getGitDetails();
	}
}