.class public final Lc/d/a/d/j;
.super Lc/d/b/a/a/w/b;
.source ""


# instance fields
.field public final a:Lcom/google/ads/mediation/AbstractAdViewAdapter;

.field public final b:Lc/d/b/a/a/x/k;


# direct methods
.method public constructor <init>(Lcom/google/ads/mediation/AbstractAdViewAdapter;Lc/d/b/a/a/x/k;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/a/w/b;-><init>()V

    iput-object p1, p0, Lc/d/a/d/j;->a:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    iput-object p2, p0, Lc/d/a/d/j;->b:Lc/d/b/a/a/x/k;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/a/l;)V
    .locals 2

    iget-object v0, p0, Lc/d/a/d/j;->b:Lc/d/b/a/a/x/k;

    iget-object v1, p0, Lc/d/a/d/j;->a:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    check-cast v0, Lc/d/b/a/e/a/wd;

    invoke-virtual {v0, v1, p1}, Lc/d/b/a/e/a/wd;->d(Lcom/google/android/gms/ads/mediation/MediationInterstitialAdapter;Lc/d/b/a/a/a;)V

    return-void
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 3

    check-cast p1, Lc/d/b/a/a/w/a;

    iget-object v0, p0, Lc/d/a/d/j;->a:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    iput-object p1, v0, Lcom/google/ads/mediation/AbstractAdViewAdapter;->zzb:Lc/d/b/a/a/w/a;

    new-instance v1, Lc/d/a/d/k;

    iget-object v2, p0, Lc/d/a/d/j;->b:Lc/d/b/a/a/x/k;

    invoke-direct {v1, v0, v2}, Lc/d/a/d/k;-><init>(Lcom/google/ads/mediation/AbstractAdViewAdapter;Lc/d/b/a/a/x/k;)V

    invoke-virtual {p1, v1}, Lc/d/b/a/a/w/a;->b(Lc/d/b/a/a/k;)V

    iget-object p1, p0, Lc/d/a/d/j;->b:Lc/d/b/a/a/x/k;

    iget-object v0, p0, Lc/d/a/d/j;->a:Lcom/google/ads/mediation/AbstractAdViewAdapter;

    check-cast p1, Lc/d/b/a/e/a/wd;

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/wd;->f(Lcom/google/android/gms/ads/mediation/MediationInterstitialAdapter;)V

    return-void
.end method
