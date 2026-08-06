# Spring Boot Redis

## Connect
```
docker exec -it redis redis-cli
```
[Redis Cloud](https://cloud.redis.io/#/databases/14464426/subscription/3341231/view-bdb/configuration)
```
docker exec -it redis redis-cli --no-auth-warning -u redis://default:${REDIS_PWD}@${REDIS_HOST}:${REDIS_PORT}
```

## Index
```
> FT._LIST
> FT.INFO idx:smpl_restaurant
```

## FT.DROPINDEX
```
> FT.DROPINDEX idx:smpl_restaurant
```

## Create the new upgraded index
```
> FT.CREATE idx:smpl_restaurant ON JSON PREFIX 1 sample_restaurant: SCHEMA $.id AS id NUMERIC SORTABLE $.name AS name TEXT $.cuisine AS cuisine TAG $.location AS location GEO
```
```
> FT.SEARCH idx:smpl_restaurant @cuisine:{Japanese}
```

## Search data
1. Search by name
```
> FT.SEARCH idx:smpl_restaurant "@name:Dragon Noodle"
```
2. Search by ID(Since $.id is NUMERIC and SORTABLE)
```
> FT.SEARCH idx:smpl_restaurant "@id:[1 3]"
```
3. Combine Filters & Sort (e.g., Japanese restaurants sorted by ID)
```
> FT.SEARCH idx:smpl_restaurant "@cuisine:Japanese" SORTBY id ASC
```

## Delete all
docker exec redis redis-cli --no-auth-warning -u redis://default:${REDIS_PWD}@${REDIS_HOST}:${REDIS_PORT} --scan --pattern "sample_restaurant:*" | xargs docker exec redis redis-cli --no-auth-warning -u redis://default:${REDIS_PWD}@${REDIS_HOST}:${REDIS_PORT} del