class GitRunnerOne{
	
	public static void main(String[] args){
		
		Git git = new Git();
		
		git.gitId =102;
		git.gitName = "Git Lab";
		
		Repository repo = getRepositoryDetails();
		
		git.createRepository(repo);
		
		git.getGitDetails();
	}
	
	public static Repository getRepositoryDetails(){
		Repository r = new Repository();
		r.repoId = 2;
		r.repoName = "AI-Project";
		return r;
	}
}