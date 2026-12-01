.class public final Lc/d/b/a/e/a/mu0;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/yn2;

.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/ut0;

.field public final d:Lc/d/b/a/e/a/tm;

.field public final e:Ljava/lang/String;

.field public final f:Lc/d/b/a/e/a/mk1;

.field public final g:Lc/d/b/a/a/v/b/v0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/ut0;Ljava/lang/String;Lc/d/b/a/e/a/mk1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/mu0;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/mu0;->d:Lc/d/b/a/e/a/tm;

    iput-object p3, p0, Lc/d/b/a/e/a/mu0;->a:Lc/d/b/a/e/a/yn2;

    iput-object p4, p0, Lc/d/b/a/e/a/mu0;->c:Lc/d/b/a/e/a/ut0;

    iput-object p5, p0, Lc/d/b/a/e/a/mu0;->e:Ljava/lang/String;

    iput-object p6, p0, Lc/d/b/a/e/a/mu0;->f:Lc/d/b/a/e/a/mk1;

    .line 1
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/mu0;->g:Lc/d/b/a/a/v/b/v0;

    return-void
.end method

.method public static final a(Landroid/database/sqlite/SQLiteDatabase;Ljava/util/ArrayList;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/database/sqlite/SQLiteDatabase;",
            "Ljava/util/ArrayList<",
            "Lc/d/b/a/e/a/eq2;",
            ">;)V"
        }
    .end annotation

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    move-wide v4, v1

    :goto_0
    if-ge v3, v0, :cond_1

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/d/b/a/e/a/eq2;

    invoke-virtual {v6}, Lc/d/b/a/e/a/eq2;->y()Lc/d/b/a/e/a/kp2;

    move-result-object v7

    sget-object v8, Lc/d/b/a/e/a/kp2;->d:Lc/d/b/a/e/a/kp2;

    if-ne v7, v8, :cond_0

    invoke-virtual {v6}, Lc/d/b/a/e/a/eq2;->x()J

    move-result-wide v7

    cmp-long v7, v7, v4

    if-lez v7, :cond_0

    invoke-virtual {v6}, Lc/d/b/a/e/a/eq2;->x()J

    move-result-wide v4

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    cmp-long p1, v4, v1

    if-eqz p1, :cond_2

    new-instance p1, Landroid/content/ContentValues;

    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const-string v1, "value"

    invoke-virtual {p1, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    const/4 v0, 0x0

    const-string v1, "offline_signal_statistics"

    const-string v2, "statistic_name = \'last_successful_request_time\'"

    invoke-virtual {p0, v1, p1, v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    :cond_2
    return-void
.end method
