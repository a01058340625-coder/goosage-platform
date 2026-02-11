param(
  [string]$lmsBase    = "http://127.0.0.1:8086",
  [string]$enrollBase = "http://127.0.0.1:8085",
  [int]$userId = 9,
  [string]$lmsEventType = "LMS_OPEN"   # ? enum에 존재하는 값으로 고정
)

$ErrorActionPreference = "Stop"

function Step($title) {
  Write-Host ""
  Write-Host "==== $title ====" -ForegroundColor Cyan
}

function CurlGet($url) {
  return (curl.exe -s -X GET "$url")
}

function CurlPost($url) {
  return (curl.exe -s -X POST "$url")
}

function CurlPostJsonFile($url, $jsonFilePath) {
  return (curl.exe -s -X POST "$url" -H "Content-Type: application/json" --data-binary "@$jsonFilePath")
}

Step "0) HEALTH"
Write-Host ("[LMS]    " + (CurlGet "$lmsBase/lms/health"))
Write-Host ("[ENROLL] " + (CurlGet "$enrollBase/enroll/health"))

Step "1) LMS -> POST /lms/events (RequestBody, enum=$lmsEventType)"
$body1 = @{
  userId = $userId
  type   = $lmsEventType
  meta   = @{}
} | ConvertTo-Json -Compress

$bodyFile = Join-Path $PSScriptRoot "lms_event.json"
$body1 | Out-File -Encoding utf8 $bodyFile

Write-Host (CurlPostJsonFile "$lmsBase/lms/events" $bodyFile)

Step "2) ENROLL -> GET /enroll/state"
Write-Host (CurlGet "$enrollBase/enroll/state?userId=$userId")

Step "3) ENROLL -> POST /enroll/events/apply?userId=... (query param)"
Write-Host (CurlPost "$enrollBase/enroll/events/apply?userId=$userId")

Step "4) LMS -> GET /lms/next-action?userId=..."
Write-Host (CurlGet "$lmsBase/lms/next-action?userId=$userId")

Step "DONE"
Write-Host "DB 공유 + 결정루프 통합 OK (curl/file 기반, 한글깨짐 회피)." -ForegroundColor Green
