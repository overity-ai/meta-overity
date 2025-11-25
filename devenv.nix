{ pkgs, lib, config, inputs, ... }:
{
	packages = with pkgs; [
		kas
		bmaptool
		mkpasswd
		tree
	];
}
