.class public final Lc/d/b/a/e/a/fo0;
.super Lc/d/b/a/e/a/gj;
.source ""


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/ho0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ho0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/fo0;->b:Lc/d/b/a/e/a/ho0;

    invoke-direct {p0}, Lc/d/b/a/e/a/gj;-><init>()V

    return-void
.end method


# virtual methods
.method public final G(I)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/fo0;->b:Lc/d/b/a/e/a/ho0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/ho0;->b:Lc/d/b/a/e/a/yn0;

    .line 2
    iget-wide v2, v0, Lc/d/b/a/e/a/ho0;->a:J

    .line 3
    invoke-virtual {v1, v2, v3, p1}, Lc/d/b/a/e/a/yn0;->c(JI)V

    return-void
.end method

.method public final c()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/fo0;->b:Lc/d/b/a/e/a/ho0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/ho0;->b:Lc/d/b/a/e/a/yn0;

    .line 2
    iget-wide v2, v0, Lc/d/b/a/e/a/ho0;->a:J

    .line 3
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lc/d/b/a/e/a/xn0;

    const-string v4, "rewarded"

    invoke-direct {v0, v4}, Lc/d/b/a/e/a/xn0;-><init>(Ljava/lang/String;)V

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    .line 4
    iput-object v2, v0, Lc/d/b/a/e/a/xn0;->a:Ljava/lang/Long;

    const-string v2, "onRewardedAdLoaded"

    .line 5
    iput-object v2, v0, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 6
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final s(Lc/d/b/a/e/a/xr2;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/fo0;->b:Lc/d/b/a/e/a/ho0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/ho0;->b:Lc/d/b/a/e/a/yn0;

    .line 2
    iget-wide v2, v0, Lc/d/b/a/e/a/ho0;->a:J

    .line 3
    iget p1, p1, Lc/d/b/a/e/a/xr2;->b:I

    invoke-virtual {v1, v2, v3, p1}, Lc/d/b/a/e/a/yn0;->c(JI)V

    return-void
.end method
