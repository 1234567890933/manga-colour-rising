.class public Lb/w/h$b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/w/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Ljava/lang/String;

.field public c:Lb/w/p;

.field public d:Lb/w/c0;

.field public e:Lb/w/h;


# direct methods
.method public constructor <init>(Landroid/view/View;Ljava/lang/String;Lb/w/h;Lb/w/c0;Lb/w/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/w/h$b;->a:Landroid/view/View;

    iput-object p2, p0, Lb/w/h$b;->b:Ljava/lang/String;

    iput-object p5, p0, Lb/w/h$b;->c:Lb/w/p;

    iput-object p4, p0, Lb/w/h$b;->d:Lb/w/c0;

    iput-object p3, p0, Lb/w/h$b;->e:Lb/w/h;

    return-void
.end method
