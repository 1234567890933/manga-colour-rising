.class public final Lc/d/b/a/e/a/m10;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/hg1;

.field public final b:Lc/d/b/a/e/a/wf1;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/m10;->a:Lc/d/b/a/e/a/hg1;

    iput-object p2, p0, Lc/d/b/a/e/a/m10;->b:Lc/d/b/a/e/a/wf1;

    if-nez p3, :cond_0

    const-string p3, "com.google.ads.mediation.admob.AdMobAdapter"

    :cond_0
    iput-object p3, p0, Lc/d/b/a/e/a/m10;->c:Ljava/lang/String;

    return-void
.end method
