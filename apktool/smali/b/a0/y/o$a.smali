.class public Lb/a0/y/o$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/a0/y/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lb/a0/y/r/a;

.field public c:Lb/a0/y/t/t/a;

.field public d:Lb/a0/c;

.field public e:Landroidx/work/impl/WorkDatabase;

.field public f:Ljava/lang/String;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lb/a0/y/e;",
            ">;"
        }
    .end annotation
.end field

.field public h:Landroidx/work/WorkerParameters$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb/a0/c;Lb/a0/y/t/t/a;Lb/a0/y/r/a;Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/work/WorkerParameters$a;

    invoke-direct {v0}, Landroidx/work/WorkerParameters$a;-><init>()V

    iput-object v0, p0, Lb/a0/y/o$a;->h:Landroidx/work/WorkerParameters$a;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lb/a0/y/o$a;->a:Landroid/content/Context;

    iput-object p3, p0, Lb/a0/y/o$a;->c:Lb/a0/y/t/t/a;

    iput-object p4, p0, Lb/a0/y/o$a;->b:Lb/a0/y/r/a;

    iput-object p2, p0, Lb/a0/y/o$a;->d:Lb/a0/c;

    iput-object p5, p0, Lb/a0/y/o$a;->e:Landroidx/work/impl/WorkDatabase;

    iput-object p6, p0, Lb/a0/y/o$a;->f:Ljava/lang/String;

    return-void
.end method
