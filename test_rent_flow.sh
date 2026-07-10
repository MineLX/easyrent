#!/bin/bash

set -e

BASE_URL="http://localhost:48080/admin-api"

# 管理员登录
ADMIN_TOKEN=$(curl -s -X POST "$BASE_URL/system/auth/login" \
  -H "Content-Type: application/json" \
  -H "tenant-id: 1" \
  -d '{"username":"admin","password":"admin123"}' | python3 -c "import sys,json; print(json.load(sys.stdin)['data']['accessToken'])")
echo "Admin token: $ADMIN_TOKEN"

echo ""
echo "=== 1. 房东创建房源 ==="
HOUSE_ID=$(curl -s -X POST "$BASE_URL/rent/landlord/house/create" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "tenant-id: 1" \
  -d '{
    "houseName": "测试房源-精装修一居室",
    "address": "北京市朝阳区建国路88号",
    "city": "北京市",
    "district": "朝阳区",
    "street": "建国路",
    "houseNumber": "88号",
    "roomCount": 1,
    "bathroomCount": 1,
    "floor": 15,
    "totalFloor": 30,
    "area": 55.5,
    "houseType": 1,
    "decoration": 2,
    "rentAmount": 3500,
    "paymentType": 1,
    "leaseTerm": 12,
    "description": "精装修，家具家电齐全，拎包入住",
    "photos": "photo1.jpg,photo2.jpg",
    "facilities": "空调,洗衣机,冰箱,热水器",
    "tags": "近地铁,精装修"
  }' | python3 -c "import sys,json; data=json.load(sys.stdin); print(data.get('data', 'error: ' + str(data)))")
echo "House ID: $HOUSE_ID"

echo ""
echo "=== 2. 租客查询房源列表 ==="
curl -s -X GET "$BASE_URL/rent/tenant/house/page?pageNo=1&pageSize=10" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "tenant-id: 1" | python3 -m json.tool

echo ""
echo "=== 3. 租客查询房源详情 ==="
curl -s -X GET "$BASE_URL/rent/tenant/house/get?id=$HOUSE_ID" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "tenant-id: 1" | python3 -m json.tool

echo ""
echo "=== 4. 租客申请租房 ==="
APPLICATION_ID=$(curl -s -X POST "$BASE_URL/rent/tenant/application/create" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "tenant-id: 1" \
  -d "{
    \"houseId\": $HOUSE_ID,
    \"expectedLeaseTerm\": 12,
    \"content\": \"我想租这套房子，请房东联系我\"
  }" | python3 -c "import sys,json; data=json.load(sys.stdin); print(data.get('data', 'error: ' + str(data)))")
echo "Application ID: $APPLICATION_ID"

echo ""
echo "=== 5. 租客查询我的申请列表 ==="
curl -s -X GET "$BASE_URL/rent/tenant/application/page?pageNo=1&pageSize=10" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "tenant-id: 1" | python3 -m json.tool

echo ""
echo "=== 6. 房东查询申请列表 ==="
curl -s -X GET "$BASE_URL/rent/landlord/application/page?pageNo=1&pageSize=10" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "tenant-id: 1" | python3 -m json.tool

echo ""
echo "=== 7. 房东同意申请 ==="
curl -s -X POST "$BASE_URL/rent/landlord/application/approve?id=$APPLICATION_ID" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "tenant-id: 1" | python3 -m json.tool

echo ""
echo "=== 集成测试完成 ==="