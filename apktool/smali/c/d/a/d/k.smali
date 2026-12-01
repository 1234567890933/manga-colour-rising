.class public final Lc/d/a/d/k;
.super Lc/d/b/a/a/k;
.source ""


# instance fields
.field public final a:Lcom/google/ads/mediation/AbstractAdViewAdapter;

.field public final b:Lc/d/b/a/a/x/k;


# direct methods
.method public constructor <init>(Lcom/google/ads/mediation/AbstractAdViewAdapter;Lc/d/b/a/a/x/k;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/a/k;-><init>()V

    iput-object p1, p0, Lc/d/a/d/k;->a:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    iput-object p2, p0, Lc/d/a/d/k;->b:Lc/d/b/a/a/x/k;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/k;->b:Lc/d/b/a/a/x/k;

    iget-object v1, p0, Lc/d/a/d/k;->a:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    check-cast v0, Lc/d/b/a/e/a/wd;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/wd;->a(Lcom/google/android/gms/ads/mediation/MediationInterstitialAdapter;)V

    return-void
.end method

.method public final c()V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/k;->b:Lc/d/b/a/a/x/k;

    iget-object v1, p0, Lc/d/a/d/k;->a:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    check-cast v0, Lc/d/b/a/e/a/wd;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/wd;->g(Lcom/google/android/gms/ads/mediation/MediationInterstitialAdapter;)V

    return-void
.end method
