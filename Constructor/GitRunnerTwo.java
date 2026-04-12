class GitRunnerTwo{
	
	public static void main(String[] args){
		
		Repository repo = new Repository(3, "Mobile_App");
		
		Git git = new Git(103, "Bit Bucket", repo);
		
		git.getGitDetails();
	}
}