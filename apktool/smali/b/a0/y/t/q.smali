.class public Lb/a0/y/t/q;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/r;


# static fields
.field public static final c:Ljava/lang/String;


# instance fields
.field public final a:Landroidx/work/impl/WorkDatabase;

.field public final b:Lb/a0/y/t/t/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkProgressUpdater"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/t/q;->c:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/WorkDatabase;Lb/a0/y/t/t/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/t/q;->a:Landroidx/work/impl/WorkDatabase;

    iput-object p2, p0, Lb/a0/y/t/q;->b:Lb/a0/y/t/t/a;

    return-void
.end method
