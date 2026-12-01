.class public final Lc/d/b/a/e/a/go0;
.super Lc/d/b/a/e/a/dj;
.source ""


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/ho0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ho0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/go0;->b:Lc/d/b/a/e/a/ho0;

    invoke-direct {p0}, Lc/d/b/a/e/a/dj;-><init>()V

    return-void
.end method


# virtual methods
.method public final G2(Lc/d/b/a/e/a/aj;)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/go0;->b:Lc/d/b/a/e/a/ho0;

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

    const-string v2, "onUserEarnedReward"

    .line 5
    iput-object v2, v0, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 6
    invoke-interface {p1}, Lc/d/b/a/e/a/aj;->c()Ljava/lang/String;

    move-result-object v2

    .line 7
    iput-object v2, v0, Lc/d/b/a/e/a/xn0;->e:Ljava/lang/String;

    .line 8
    invoke-interface {p1}, Lc/d/b/a/e/a/aj;->d()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 9
    iput-object p1, v0, Lc/d/b/a/e/a/xn0;->f:Ljava/lang/Integer;

    .line 10
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final b0(Lc/d/b/a/e/a/xr2;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/go0;->b:Lc/d/b/a/e/a/ho0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/ho0;->b:Lc/d/b/a/e/a/yn0;

    .line 2
    iget-wide v2, v0, Lc/d/b/a/e/a/ho0;->a:J

    .line 3
    iget p1, p1, Lc/d/b/a/e/a/xr2;->b:I

    invoke-virtual {v1, v2, v3, p1}, Lc/d/b/a/e/a/yn0;->d(JI)V

    return-void
.end method

.method public final c()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/go0;->b:Lc/d/b/a/e/a/ho0;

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

    const-string v2, "onRewardedAdOpened"

    .line 5
    iput-object v2, v0, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 6
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final d()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/go0;->b:Lc/d/b/a/e/a/ho0;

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

    const-string v2, "onRewardedAdClosed"

    .line 5
    iput-object v2, v0, Lc/d/b/a/e/a/xn0;->c:Ljava/lang/String;

    .line 6
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/yn0;->e(Lc/d/b/a/e/a/xn0;)V

    return-void
.end method

.method public final h()V
    .locals 0

    return-void
.end method

.method public final x3(I)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/go0;->b:Lc/d/b/a/e/a/ho0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/ho0;->b:Lc/d/b/a/e/a/yn0;

    .line 2
    iget-wide v2, v0, Lc/d/b/a/e/a/ho0;->a:J

    .line 3
    invoke-virtual {v1, v2, v3, p1}, Lc/d/b/a/e/a/yn0;->d(JI)V

    return-void
.end method
