.class public final synthetic Lc/d/b/a/e/a/ou0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gj1;


# instance fields
.field public final a:Lc/d/b/a/e/a/sm;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/sm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ou0;->a:Lc/d/b/a/e/a/sm;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ou0;->a:Lc/d/b/a/e/a/sm;

    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    .line 1
    invoke-static {p1, v0}, Lc/d/b/a/e/a/uu0;->f(Landroid/database/sqlite/SQLiteDatabase;Lc/d/b/a/e/a/sm;)V

    const/4 p1, 0x0

    return-object p1
.end method
