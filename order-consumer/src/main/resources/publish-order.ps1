$RabbitUrl = "http://localhost:15672"
$User      = "guest"
$Pass      = "guest"
$Exchange  = "orders.exchange"
$Queue     = "pedidos"

function Publish-Order($order) {
    $payload = $order | ConvertTo-Json -Depth 5 -Compress

    $body = @{
        properties       = @{ delivery_mode = 2; content_type = "application/json" }
        routing_key      = $Queue
        payload          = $payload
        payload_encoding = "string"
    } | ConvertTo-Json -Depth 5 -Compress

    $tmp = New-TemporaryFile
    [IO.File]::WriteAllText($tmp.FullName, $body, (New-Object Text.UTF8Encoding $false))

    curl.exe -s -u "${User}:${Pass}" `
        -H "content-type: application/json" `
        -X POST "$RabbitUrl/api/exchanges/%2F/$Exchange/publish" `
        --data-binary "@$($tmp.FullName)"
    Write-Host ""

    Remove-Item $tmp.FullName
}

Write-Host "Publishing orders to RabbitMQ..."

$BaseOrderId = [DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds()

Publish-Order @{
    codigoPedido  = ($BaseOrderId + 1)
    codigoCliente = 1
    itens = @(
        @{ produto = ("l" + [char]0x00E1 + "pis");   quantidade = 100; preco = 1.10 },
        @{ produto = "journal"; quantidade = 10;  preco = 1.00 }
    )
}

Publish-Order @{
    codigoPedido  = ($BaseOrderId + 2)
    codigoCliente = 1
    itens = @(
        @{ produto = "pen"; quantidade = 5; preco = 2.0 }
    )
}

Publish-Order @{
    codigoPedido  = ($BaseOrderId + 3)
    codigoCliente = 2
    itens = @(
        @{ produto = "bag"; quantidade = 2; preco = 80.00 }
    )
}

Write-Host "Publication finalized!"