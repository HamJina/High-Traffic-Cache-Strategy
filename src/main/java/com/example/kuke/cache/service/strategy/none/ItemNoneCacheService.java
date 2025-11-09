package com.example.kuke.cache.service.strategy.none;

import com.example.kuke.cache.common.cache.CacheStrategy;
import com.example.kuke.cache.common.cache.KukeCacheEvict;
import com.example.kuke.cache.common.cache.KukeCachePut;
import com.example.kuke.cache.common.cache.KukeCacheable;
import com.example.kuke.cache.model.ItemCreateRequest;
import com.example.kuke.cache.model.ItemUpdateRequest;
import com.example.kuke.cache.service.ItemCacheService;
import com.example.kuke.cache.service.ItemService;
import com.example.kuke.cache.service.response.ItemPageResponse;
import com.example.kuke.cache.service.response.ItemResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ItemNoneCacheService implements ItemCacheService {
    private final ItemService itemService;

    @Override
    @KukeCacheable(
            cacheStrategy = CacheStrategy.NONE,
            cacheName = "item",
            key = "#itemId",
            ttlSeconds = 5
    )
    public ItemResponse read(Long itemId) {
        return itemService.read(itemId);
    }

    @Override
    @KukeCacheable(
            cacheStrategy = CacheStrategy.NONE,
            cacheName = "itemList",
            key = "#page + ':' + #pageSize",
            ttlSeconds = 5
    )
    public ItemPageResponse readAll(Long page, Long pageSize) {
        return itemService.readAll(page, pageSize);
    }

    @Override
    @KukeCacheable(
            cacheStrategy = CacheStrategy.NONE,
            cacheName = "itemListInfiniteScroll",
            key = "#lastItemId + ':' + #pageSize",
            ttlSeconds = 5
    )
    public ItemPageResponse readAllInfiniteScroll(Long lastItemId, Long pageSize) {
        return itemService.readAllInfiniteScroll(lastItemId, pageSize);
    }

    @Override
    public ItemResponse create(ItemCreateRequest request) {
        return itemService.create(request);
    }

    @Override
    @KukeCachePut(
            cacheStrategy = CacheStrategy.NONE,
            cacheName = "item",
            key = "#itemId",
            ttlSeconds = 5
    )
    public ItemResponse update(Long itemId, ItemUpdateRequest request) {
        return itemService.update(itemId, request);
    }

    @Override
    @KukeCacheEvict(
            cacheStrategy = CacheStrategy.NONE,
            cacheName = "item",
            key = "#itemId"
    )
    public void delete(Long itemId) {
        itemService.delete(itemId);
    }

    @Override
    public boolean supports(CacheStrategy cacheStrategy) {
        return CacheStrategy.NONE == cacheStrategy;
    }
}
