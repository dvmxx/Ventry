seed:
	PGPASSWORD=admin psql -h 0.0.0.0 -U admin -d ventry -f src/main/resources/seeding/bootstrap.sql

query:
	# requires pspg and fzf to be installed
	@export PGPASSWORD=admin; \
	TABLE=$$(psql -h 0.0.0.0 -U admin -d ventry -t -c "SELECT tablename FROM pg_tables WHERE schemaname='public' ORDER BY tablename;" | fzf | xargs); \
	[ -z "$$TABLE" ] && echo "No table selected" && exit 1; \
	pspg -b -h 0.0.0.0 -U admin -d ventry --watch=3 --query="SELECT * FROM (SELECT * FROM \"$$TABLE\" LIMIT 5) t;"

.PHONY: seed query
