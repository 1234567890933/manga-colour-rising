.class public final synthetic Lc/d/b/a/e/a/su0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gj1;


# instance fields
.field public final a:Lc/d/b/a/e/a/uu0;

.field public final b:Lc/d/b/a/e/a/xu0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xu0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/su0;->a:Lc/d/b/a/e/a/uu0;

    iput-object p2, p0, Lc/d/b/a/e/a/su0;->b:Lc/d/b/a/e/a/xu0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/su0;->a:Lc/d/b/a/e/a/uu0;

    iget-object v1, p0, Lc/d/b/a/e/a/su0;->b:Lc/d/b/a/e/a/xu0;

    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Landroid/content/ContentValues;

    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    iget-wide v3, v1, Lc/d/b/a/e/a/xu0;->a:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    const-string v4, "timestamp"

    invoke-virtual {v2, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    iget-object v3, v1, Lc/d/b/a/e/a/xu0;->b:Ljava/lang/String;

    const-string v4, "gws_query_id"

    invoke-virtual {v2, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, v1, Lc/d/b/a/e/a/xu0;->c:Ljava/lang/String;

    const-string v4, "url"

    invoke-virtual {v2, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget v1, v1, Lc/d/b/a/e/a/xu0;->d:I

    add-int/lit8 v1, v1, -0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v3, "event_state"

    invoke-virtual {v2, v3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    const-string v1, "offline_buffered_pings"

    const/4 v3, 0x0

    invoke-virtual {p1, v1, v3, v2}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 2
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 3
    iget-object p1, v0, Lc/d/b/a/e/a/uu0;->b:Landroid/content/Context;

    invoke-static {p1}, Lc/d/b/a/a/v/b/g1;->b(Landroid/content/Context;)Lc/d/b/a/a/v/b/g0;

    move-result-object p1

    if-eqz p1, :cond_0

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/uu0;->b:Landroid/content/Context;

    .line 4
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 5
    invoke-interface {p1, v1}, Lc/d/b/a/a/v/b/g0;->zzf(Lc/d/b/a/c/a;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "Failed to schedule offline ping sender."

    invoke-static {v0, p1}, Lb/v/c;->O0(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    return-object v3
.end method
