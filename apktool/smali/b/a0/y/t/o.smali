.class public Lb/a0/y/t/o;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/i;


# instance fields
.field public final a:Lb/a0/y/t/t/a;

.field public final b:Lb/a0/y/r/a;

.field public final c:Lb/a0/y/s/q;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "WMFgUpdater"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/WorkDatabase;Lb/a0/y/r/a;Lb/a0/y/t/t/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lb/a0/y/t/o;->b:Lb/a0/y/r/a;

    iput-object p3, p0, Lb/a0/y/t/o;->a:Lb/a0/y/t/t/a;

    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object p1

    iput-object p1, p0, Lb/a0/y/t/o;->c:Lb/a0/y/s/q;

    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;Ljava/util/UUID;Lb/a0/h;)Lc/d/c/a/a/a;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/UUID;",
            "Lb/a0/h;",
            ")",
            "Lc/d/c/a/a/a<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v6, Lb/a0/y/t/s/c;

    invoke-direct {v6}, Lb/a0/y/t/s/c;-><init>()V

    .line 2
    iget-object v7, p0, Lb/a0/y/t/o;->a:Lb/a0/y/t/t/a;

    new-instance v8, Lb/a0/y/t/o$a;

    move-object v0, v8

    move-object v1, p0

    move-object v2, v6

    move-object v3, p2

    move-object v4, p3

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lb/a0/y/t/o$a;-><init>(Lb/a0/y/t/o;Lb/a0/y/t/s/c;Ljava/util/UUID;Lb/a0/h;Landroid/content/Context;)V

    check-cast v7, Lb/a0/y/t/t/b;

    .line 3
    iget-object p1, v7, Lb/a0/y/t/t/b;->a:Lb/a0/y/t/j;

    invoke-virtual {p1, v8}, Lb/a0/y/t/j;->execute(Ljava/lang/Runnable;)V

    return-object v6
.end method
