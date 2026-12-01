.class public final Lc/d/b/a/e/a/if;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/a/v/a/r;


# instance fields
.field public final synthetic b:Lcom/google/android/gms/internal/ads/zzasu;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/ads/zzasu;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/if;->b:Lcom/google/android/gms/internal/ads/zzasu;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final R2()V
    .locals 1

    const-string v0, "AdMobCustomTabsAdapter overlay is resumed."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    return-void
.end method

.method public final f3(I)V
    .locals 1

    const-string p1, "AdMobCustomTabsAdapter overlay is closed."

    invoke-static {p1}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/if;->b:Lcom/google/android/gms/internal/ads/zzasu;

    .line 1
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/zzasu;->b:Lc/d/b/a/a/x/k;

    .line 2
    check-cast v0, Lc/d/b/a/e/a/wd;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/wd;->a(Lcom/google/android/gms/ads/mediation/MediationInterstitialAdapter;)V

    return-void
.end method

.method public final h0()V
    .locals 2

    const-string v0, "Opening AdMobCustomTabsAdapter overlay."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/if;->b:Lcom/google/android/gms/internal/ads/zzasu;

    .line 1
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/zzasu;->b:Lc/d/b/a/a/x/k;

    .line 2
    check-cast v1, Lc/d/b/a/e/a/wd;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/wd;->g(Lcom/google/android/gms/ads/mediation/MediationInterstitialAdapter;)V

    return-void
.end method

.method public final n3()V
    .locals 1

    const-string v0, "AdMobCustomTabsAdapter overlay is paused."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    return-void
.end method

.method public final p2()V
    .locals 0

    return-void
.end method
