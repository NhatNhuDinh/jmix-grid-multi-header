package com.company.mutilheader.repository;

import com.company.mutilheader.entity.Asset;
import io.jmix.core.repository.JmixDataRepository;

import java.util.UUID;

public interface AssetRepository extends JmixDataRepository<Asset, UUID> {
}