.class public final Lc/d/b/a/e/a/zq0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/hg1;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/ar0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ar0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/zq0;->a:Lc/d/b/a/e/a/ar0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->I3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    sget-object v0, Lc/d/b/a/e/a/ar0;->f:Ljava/util/regex/Pattern;

    .line 4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lc/d/b/a/e/a/zq0;->a:Lc/d/b/a/e/a/ar0;

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/ar0;->e:Lc/d/b/a/e/a/yt0;

    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1

    .line 7
    iget-object v1, v0, Lc/d/b/a/e/a/yt0;->e:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iput p1, v0, Lc/d/b/a/e/a/yt0;->a:I

    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_0
    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 3

    check-cast p1, Lc/d/b/a/e/a/hg1;

    sget-object v0, Lc/d/b/a/e/a/w2;->I3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/zq0;->a:Lc/d/b/a/e/a/ar0;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/ar0;->e:Lc/d/b/a/e/a/yt0;

    .line 4
    iget-object v1, p1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v1, v1, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget v1, v1, Lc/d/b/a/e/a/zf1;->e:I

    .line 5
    iget-object v2, v0, Lc/d/b/a/e/a/yt0;->e:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iput v1, v0, Lc/d/b/a/e/a/yt0;->a:I

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    iget-object v0, p0, Lc/d/b/a/e/a/zq0;->a:Lc/d/b/a/e/a/ar0;

    .line 7
    iget-object v0, v0, Lc/d/b/a/e/a/ar0;->e:Lc/d/b/a/e/a/yt0;

    .line 8
    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object p1, p1, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget-wide v1, p1, Lc/d/b/a/e/a/zf1;->f:J

    .line 9
    iget-object p1, v0, Lc/d/b/a/e/a/yt0;->f:Ljava/lang/Object;

    monitor-enter p1

    :try_start_1
    iput-wide v1, v0, Lc/d/b/a/e/a/yt0;->b:J

    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :catchall_1
    move-exception p1

    .line 10
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1

    :cond_0
    return-void
.end method
